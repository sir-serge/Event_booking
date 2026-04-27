$path = "E:\Desktop\event_booking\.git"
$user = [System.Security.Principal.WindowsIdentity]::GetCurrent().Name
$acl = Get-Acl $path
$acl.SetAccessRuleProtection($true, $false)

foreach ($entry in @($acl.Access)) {
    if ($entry.IdentityReference -eq $user -and $entry.AccessControlType -eq "Deny") {
        [void]$acl.RemoveAccessRuleSpecific($entry)
    }
}

$rule = New-Object System.Security.AccessControl.FileSystemAccessRule(
    $user,
    "FullControl",
    "ContainerInherit,ObjectInherit",
    "None",
    "Allow"
)

$acl.SetAccessRule($rule)
Set-Acl -Path $path -AclObject $acl
