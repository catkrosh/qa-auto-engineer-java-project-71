build: test lint
	./gradlew clean build

install:
	./gradlew clean install

run-dist: install 
	./build/install/app/bin/app

lint:
	./gradlew spotlessCheck

test:
	./gradlew test

.PHONY: build
