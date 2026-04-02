APP_NAME=teamupmmk/teamup-api
VERSION="latest"

.PHONY: build push all

build:
	docker build -t $(APP_NAME):$(VERSION) .

push:
	docker push $(APP_NAME):$(VERSION)

all: build push

code_format: 
	mvn spotless:apply

