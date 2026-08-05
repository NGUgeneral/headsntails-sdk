.PHONY: all proto-python proto-go clean

all: proto-python proto-go

proto-python:
	@$(MAKE) -C python proto

proto-go:
	@python -c "import os; os.makedirs('go/v1', exist_ok=True)"
	python -m grpc_tools.protoc \
		-I=proto/headsntails/v1 \
		--go_out=go/v1 --go_opt=paths=source_relative \
		--go-grpc_out=go/v1 --go-grpc_opt=paths=source_relative \
		proto/headsntails/v1/flag.proto

clean:
	@$(MAKE) -C python clean
	python -c "import shutil, os; [shutil.rmtree(f) for f in ['go/v1'] if os.path.exists(f)]"