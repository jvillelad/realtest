provider "aws" {
  region = "us-east-1"
}

resource "aws_security_group" "open_all" {
  name        = "knox-lab-open-all"
  description = "open ingress for lab"

  ingress {
    from_port   = 0
    to_port     = 65535
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}
