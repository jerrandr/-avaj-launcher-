all: clean build exec
C = $1
build:
	@echo "Building..."
	@mkdir -p Class
	@javac -d Class src/*.java

exec:
	@echo "Executing..."
	@java -cp Class src.Main

clean:
	@echo "Cleaning..."
	@rm -f simulation.txt
	@clear
	@rm -rf Class

re: clean build exec

.PHONY: all clean build exec re