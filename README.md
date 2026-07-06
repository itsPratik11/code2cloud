# Code2Cloud: Automated Migration Engine MVP

## Project Overview
Code2Cloud is an automated migration orchestration engine engineered to accelerate the modernization of legacy application workflows into cloud-native architectures. The engine programmatically ingests legacy source code, maps existing architectural logic, and refactors core control layers into modernized, highly scalable code components. By automating structural transitions, the system mitigates manual code-rewriting errors, ensures robust type safety across decoupled layers, and establishes standardized structures ready for cloud-native deployment.

## Technical Architecture & Workflow
The core architecture operates via a centralized orchestration module, `main.py`, which manages the overarching migration pipeline lifecycle. File system boundaries, data streams, and target workspaces are isolated and controlled dynamically by `mcp_file_system.py`. 

During execution, the pipeline targets unoptimized codebases within the local directory context. For example, it processes raw legacy components like `workspace/legacy_script.js` to parse unoptimized procedural logic, untangle tightly coupled routines, and evaluate control blocks. The engine then processes and translates these parameters, outputting clean object-oriented controllers such as `workspace/ModernUserController.java`. This architecture cleanly mirrors real-world full-stack modernization workflows, transforming loose scripts into enterprise-level code patterns that adhere to industry standards.

## Technology Stack
* **Orchestration Layer:** Python 3.12 (utilizing structured modules for internal file stream handling and automation).
* **Target Environment Modules:** Java (for target object-oriented controller generation) and JavaScript (for legacy source parsing).
* **Environment Management:** Isolated Python Virtual Environments (`.venv`) to ensure strict dependency control.

## Local Installation & Setup
To deploy and explore this automated migration ecosystem locally, clone the repository and initialize the dedicated workspace context using the following sequence:

```bash
# Clone the repository directly to your workspace
git clone [https://github.com/itsPratik11/code2cloud.git](https://github.com/itsPratik11/code2cloud.git)
cd code2cloud

# Initialize a clean virtual environment for package tracking isolation
python -m venv .venv

# Activate the workspace environment (Windows PowerShell)
.\.venv\Scripts\Activate.ps1
