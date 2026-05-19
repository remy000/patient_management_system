#!/bin/bash

# Define variables
APP_NAME="target/dental_clinic_system-0.0.1-SNAPSHOT.jar"  # Replace with your JAR file name
LOG_FILE="app.log"                    # Log file name
PID_FILE="app.pid"                    # File to store the process ID

start() {
    if [ -f $PID_FILE ]; then
        echo "Application is already running with PID: $(cat $PID_FILE)"
        exit 1
    fi

    if [ ! -f $APP_NAME ]; then
        echo "Error: JAR file $APP_NAME not found!"
        exit 1
    fi

    echo "Starting Spring Boot application..."
    nohup java -jar $APP_NAME > $LOG_FILE 2>&1 &
    echo $! > $PID_FILE
    echo "Spring Boot application started with PID: $!"
    echo "Logs are being written to $LOG_FILE"
}

stop() {
    if [ ! -f $PID_FILE ]; then
        echo "Application is not running."
        exit 1
    fi

    PID=$(cat $PID_FILE)
    echo "Stopping Spring Boot application with PID: $PID"
    kill $PID
    sleep 5
    if kill -0 $PID 2>/dev/null; then
        echo "Application did not stop. Forcing shutdown..."
        kill -9 $PID
    fi
    rm -f $PID_FILE
    echo "Application stopped."
}

restart() {
    stop
    start
}

status() {
    if [ -f $PID_FILE ] && kill -0 $(cat $PID_FILE) 2>/dev/null; then
        echo "Application is running with PID: $(cat $PID_FILE)"
    else
        echo "Application is not running."
    fi
}

case "$1" in
    start)
        start
        ;;
    stop)
        stop
        ;;
    restart)
        restart
        ;;
    status)
        status
        ;;
    *)
        echo "Usage: $0 {start|stop|restart|status}"
        exit 1
        ;;
esac
