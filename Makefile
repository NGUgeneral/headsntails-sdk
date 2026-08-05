.PHONY: all proto-python proto-go proto-js proto-csharp proto-java clean

all: proto-python proto-go proto-js proto-csharp proto-java

proto-python:
	@$(MAKE) -C python proto

proto-go:
	@python -c "import os; os.makedirs('go/v1', exist_ok=True)"
	python -m grpc_tools.protoc \
		-I=proto/headsntails/v1 \
		--go_out=go/v1 --go_opt=paths=source_relative \
		--go-grpc_out=go/v1 --go-grpc_opt=paths=source_relative \
		proto/headsntails/v1/flag.proto

proto-js:
	@python -c "import os; os.makedirs('js/v1', exist_ok=True)"
	@python -c "import os, subprocess, sys; \
		ext = '.cmd' if os.name == 'nt' else ''; \
		plugin = os.path.normpath(f'js/node_modules/.bin/protoc-gen-ts_proto{ext}'); \
		cmd = [sys.executable, '-m', 'grpc_tools.protoc', \
			'-I=proto/headsntails/v1', \
			f'--plugin=protoc-gen-ts_proto={plugin}', \
			'--ts_proto_out=js/v1', \
			'--ts_proto_opt=outputServices=grpc-js,env=node,esModuleInterop=true', \
			'proto/headsntails/v1/flag.proto']; \
		sys.exit(subprocess.run(cmd).returncode)"

proto-csharp:
	dotnet build csharp/headsntails.sdk.csproj

proto-java:
	@python -c "import os; os.makedirs('java/v1', exist_ok=True)"
	@python -c "import os, subprocess, sys; \
		cmd = ['mvn', '-f', os.path.join('java', 'pom.xml'), 'compile']; \
		sys.exit(subprocess.run(cmd, shell=(os.name == 'nt')).returncode)"

clean:
	@$(MAKE) -C python clean
	python -c "import shutil, os; \
		dirs = [ \
			'go/v1', \
			'js/v1', \
			'js/dist', \
			'csharp/v1', \
			'csharp/bin', \
			'csharp/obj', \
			'java/v1', \
			'java/target', \
		]; \
		[shutil.rmtree(d) for d in dirs if os.path.exists(d)]"