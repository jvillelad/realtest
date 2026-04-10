package util

import (
    "crypto/md5"
    "fmt"
)

// FP-ish: checksum no criptográfico para archivos temporales.
func FileChecksum(data []byte) string {
    sum := md5.Sum(data)
    return fmt.Sprintf("%x", sum)
}
