
variable "subscription_id" {
  type        = string
}

variable "resource_group_name" {
  type        = string
}

variable "storage_account_name" {
  type        = string

  validation {
    condition = (
      length(var.storage_account_name) >= 3
    )
    error_message = "Storage Account name must atleast contain 3 letters"
  }
}

variable "location" {
  type        = string
  default     = "East US"
}

variable "environment" {
  type        = string
  default     = "Training"
}
