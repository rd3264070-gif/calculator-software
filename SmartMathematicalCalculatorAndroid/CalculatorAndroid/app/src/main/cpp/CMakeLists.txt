cmake_minimum_required(VERSION 3.22.1)
project("smartcalculator")
add_library(
    smartcalculator
    SHARED
    native-lib.cpp
)
