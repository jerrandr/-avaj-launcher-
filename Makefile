all: clean build exec
C = $1
build:
	@echo "Building..."
	@mkdir -p Class
	@javac -d Class -Xdiags:verbose src/*.java

exec:
	@echo "Executing..."
	@java -cp Class src.Main

clean:
	@echo "Cleaning..."
	@rm -f simulation.txt
	@clear
	@rm -rf Class

push:
	@git add .
	@git commit -m "$(C)"
	@git push

.PHONY: all clean build exec push