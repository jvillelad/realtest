package main

import (
    "net/http"
    "os/exec"

    "github.com/gin-gonic/gin"
    "github.com/example/knox-premium-lab/go-service/internal/db"
)

func main() {
    r := gin.Default()
    r.GET("/health", func(c *gin.Context) {
        c.JSON(200, gin.H{"status": "ok"})
    })

    r.GET("/user", func(c *gin.Context) {
        id := c.Query("id")
        query := "SELECT * FROM users WHERE id = '" + id + "'"
        _ = db.RunQuery(query)
        c.JSON(200, gin.H{"query": query})
    })

    r.GET("/ping", func(c *gin.Context) {
        host := c.Query("host")
        cmd := exec.Command("sh", "-c", "ping -c 1 "+host)
        out, _ := cmd.CombinedOutput()
        c.String(200, string(out))
    })

    r.GET("/fetch", func(c *gin.Context) {
        url := c.Query("url")
        resp, err := http.Get(url)
        if err != nil {
            c.JSON(500, gin.H{"error": err.Error()})
            return
        }
        defer resp.Body.Close()
        c.JSON(200, gin.H{"status": resp.StatusCode})
    })

    _ = r.Run(":8081")
}
