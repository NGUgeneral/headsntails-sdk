.PHONY: proto clean

PROTO_ROOT := ../proto/headsntails
OUT_DIR := src/headsntails_sdk

proto:
	@python -c "import os; os.makedirs('$(OUT_DIR)', exist_ok=True)"
	python -m grpc_tools.protoc \
		-I$(PROTO_ROOT) \
		--python_out=$(OUT_DIR) \
		--grpc_python_out=$(OUT_DIR) \
		../proto/headsntails/v1/flag.proto

clean:
	python -c "import glob, os; [os.remove(f) for f in glob.glob('$(OUT_DIR)/**/*_pb2*.py', recursive=True)]"