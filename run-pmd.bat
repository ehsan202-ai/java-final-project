@echo off
echo Running PMD Analysis on ShopCartApp...
pmd.bat check -d "C:\Users\CL1™\Documents\NetBeansProjects\ShopCartApp\src" -R "C:\Users\CL1™\Documents\NetBeansProjects\ShopCartApp\ruleset.xml" -f html -r "C:\Users\CL1™\Documents\NetBeansProjects\ShopCartApp\pmd-report.html"
echo Report generated: pmd-report.html
pause
