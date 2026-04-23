import time
delimiter = ","


with open("data.csv","w") as logFile:
    header = "Time" + delimiter + "Value"
    logFile.write(header)

for value in range(100):
    timestamp = time.time()

    with open("data.csv","a") as logFile:
        line = str(timestamp) + delimiter + str(value) + "\n"
        logFile.write(line)

