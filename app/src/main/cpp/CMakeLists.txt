cmake_minimum_required(VERSION 3.22.1)
project(modeltester_native)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Placeholder library for now
# When integrating llama.cpp:
# 1. git submodule add https://github.com/ggml-org/llama.cpp.git app/src/main/cpp/llama.cpp
# 2. Uncomment the add_subdirectory and link lines below

add_library(modeltester_jni SHARED
    jni_bridge.cpp
)

find_library(log-lib log)
find_library(android-lib android)

target_link_libraries(modeltester_jni
    ${log-lib}
    ${android-lib}
)

# --- Future llama.cpp integration (uncomment when submodule is added) ---
# set(LLAMA_BUILD_TESTS OFF CACHE BOOL "" FORCE)
# set(LLAMA_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
# set(LLAMA_BUILD_SERVER OFF CACHE BOOL "" FORCE)
# set(GGML_NATIVE OFF CACHE BOOL "" FORCE)
# set(BUILD_SHARED_LIBS ON CACHE BOOL "" FORCE)
# add_subdirectory(llama.cpp)
# target_link_libraries(modeltester_jni llama ggml)
