import os

WORKSPACE_DIR = os.path.abspath("workspace/")

def read_legacy_file(file_name: str) -> str:
    target_path = os.path.abspath(os.path.join(WORKSPACE_DIR, file_name))
    if not target_path.startswith(WORKSPACE_DIR):
        raise PermissionError("Access Denied: Attempted directory traversal outside sandbox.")
    if not os.path.exists(target_path):
        return f"Error: Target file '{file_name}' not found."
    with open(target_path, "r", encoding="utf-8") as f:
        return f.read()

def write_modernized_file(file_name: str, code_content: str) -> str:
    target_path = os.path.abspath(os.path.join(WORKSPACE_DIR, file_name))
    if not target_path.startswith(WORKSPACE_DIR):
        raise PermissionError("Access Denied: Attempted unauthorized storage access.")
    with open(target_path, "w", encoding="utf-8") as f:
        f.write(code_content)
    return f"SUCCESS: Refactored asset successfully exported to workspace/{file_name}"
