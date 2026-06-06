# Huffman Compression Tool

A Java-based file compression and decompression utility that uses the Huffman Coding algorithm to reduce file size. The tool supports batch processing of files within a directory and generates compressed files with the .huff extension.

## Features
- Lossless file compression using Huffman Coding
- Batch compression of all files in a directory
- Batch decompression of .huff files
- Supports any file type (text, images, PDFs, binaries, etc.)
- Streaming-based implementation for memory efficiency
- Automatic frequency table generation and Huffman tree construction

## Project Structure
- encoder – Compression pipeline and Huffman encoding logic
- decoder – Decompression pipeline and decoding logic
- tree – Huffman tree implementation
- util – Bit-level I/O utilities and file helpers
