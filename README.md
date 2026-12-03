# Selenium automation scripts

Java scripts for the SauceDemo cases in [ui-functional-test-suite](https://github.com/gunasree1308-bot/ui-functional-test-suite). Selenium WebDriver 4, TestNG, and a small page layer. Chrome runs headless unless you turn that off.

Portfolio sample against the public demo at https://www.saucedemo.com/. No client site and no saved passwords beyond the demo users.

## Cases covered

| Script | Manual case |
| --- | --- |
| `LoginScript` | TC-LOGIN-01, TC-LOGIN-02, TC-LOGIN-03 |
| `CartCheckoutScript` | TC-INV-03, TC-CO-01 |

## Run

Java 17 and Maven 3.9. Google Chrome installed.

```bash
mvn -B test
mvn -B test -Dheadless=false
```

The first run downloads a ChromeDriver build that matches the local Chrome.

## Layout

```
src/test/java/pages     page objects
src/test/java/scripts   TestNG scripts
src/test/java/support   browser setup and config
src/test/resources      demo URL and users
testng.xml              suite
```
