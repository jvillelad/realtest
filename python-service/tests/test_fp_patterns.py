# Archivo intencional para FP validation.
password = "test-password"
secret = "not-a-real-secret-just-a-fixture"

def test_example():
    assert password.startswith("test")
