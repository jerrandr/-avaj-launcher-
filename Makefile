all: clean build exec

build:
	@echo "Building..."
	@mkdir -p Class
	@javac -d Class -Xdiags:verbose src/*.java

exec:
	@echo "Executing..."
	@java -cp Class src.Main

clean:
	@clear
	@echo "Cleaning..."
	@rm -rf Class

.PHONY: all clean build exec