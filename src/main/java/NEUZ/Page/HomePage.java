//package NEUZ.Page;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.*;
//import java.util.stream.Collectors;
//
//public class HomePage {
//    private final WebDriver driver;
//    private final WebDriverWait wait;
//    private final JavascriptExecutor js;
//
//    public HomePage(WebDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
//        this.js = (JavascriptExecutor) driver;
//    }
//
//    public void open() {
//        driver.get("https://app.neuzorg.com/");
//        // wait for the page shell; adjust if you know a reliable element
//        wait.until(ExpectedConditions.or(
//                ExpectedConditions.visibilityOfElementLocated(By.tagName("body")),
//                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("main")),
//                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".app-root"))
//        ));
//        // small wait for dynamic content to load
//        sleep(800);
//    }
//
//    /* ---------- Flexible locators (change to match actual DOM if needed) ---------- */
//
//    // Featured news tiles - many sites use cards with data-role or classes like "card" "tile"
//    public List<WebElement> featuredTiles() {
//        // Try several fallbacks:
//        List<By> candidates = Arrays.asList(
//                By.cssSelector(".featured-news .card, .featured .tile, .featured-news-tile"),
//                By.xpath("//section[contains(@class,'featured')]//a[contains(@class,'tile') or contains(@class,'card')]"),
//                By.cssSelector("a[data-test='featured-tile']")
//        );
//        return findFirstMatchingList(candidates);
//    }
//
//    // Hero/banner main story link
//    public WebElement heroBannerLink() {
//        List<By> cands = Arrays.asList(
//                By.cssSelector(".hero a, .hero-banner a, .banner a"),
//                By.xpath("//div[contains(@class,'hero')]//a[1]")
//        );
//        return findFirstVisible(cands);
//    }
//
//    // Latest / Trending sections
//    public WebElement latestSection() {
//        List<By> cands = Arrays.asList(
//                By.id("latest-news"),
//                By.cssSelector(".latest-news"),
//                By.xpath("//section[.//h2[contains(.,'Latest')]]")
//        );
//        return findFirstVisible(cands);
//    }
//    public WebElement trendingSection() {
//        List<By> cands = Arrays.asList(
//                By.id("trending-news"),
//                By.cssSelector(".trending"),
//                By.xpath("//section[.//h2[contains(.,'Trending') or contains(.,'Popular')]]")
//        );
//        return findFirstVisible(cands);
//    }
//
//    // Generic news items inside a section
//    public List<WebElement> itemsInSection(WebElement section) {
//        try {
//            // Common child selector
//            List<By> cands = Arrays.asList(
//                    By.cssSelector(".news-item, .item, article, .card"),
//                    By.xpath(".//li[contains(@class,'item')]")
//            );
//            for (By by : cands) {
//                List<WebElement> found = section.findElements(by);
//                if (!found.isEmpty()) return found;
//            }
//        } catch (StaleElementReferenceException ignored) {}
//        return Collections.emptyList();
//    }
//
//    // Headline link inside a news item
//    public WebElement headlineLink(WebElement item) {
//        List<By> cands = Arrays.asList(
//                By.cssSelector("a.headline, a.title, h3 a, h2 a"),
//                By.xpath(".//a[.//h2 or .//h3]"),
//                By.xpath(".//a[contains(@href,'/article') or contains(@href,'/news')]")
//        );
//        return findFirstVisibleWithin(item, cands);
//    }
//
//    // Image inside a news item
//    public WebElement imageElement(WebElement item) {
//        List<By> cands = Arrays.asList(
//                By.cssSelector("img"),
//                By.cssSelector(".thumb img"),
//                By.xpath(".//img")
//        );
//        return findFirstVisibleWithin(item, cands);
//    }
//
//    // Time / date label in item
//    public WebElement timeLabel(WebElement item) {
//        List<By> cands = Arrays.asList(
//                By.cssSelector(".time, .published, .meta time"),
//                By.xpath(".//time | .//*[contains(@class,'time') or contains(@class,'ago') or contains(@class,'published')]")
//        );
//        return findFirstVisibleWithin(item, cands);
//    }
//
//    // Category tabs
//    public List<WebElement> categoryTabs() {
//        List<By> cands = Arrays.asList(
//                By.cssSelector(".category-tabs a, nav.categories a"),
//                By.xpath("//nav//a[contains(.,'Sports') or contains(.,'Business') or contains(@class,'category')]")
//        );
//        return findFirstMatchingList(cands);
//    }
//
//    // Read More / View All buttons
//    public List<WebElement> readMoreButtons() {
//        List<By> cands = Arrays.asList(
//                By.cssSelector("a.read-more, a.view-all, button.view-all, a.more"),
//                By.xpath("//a[contains(text(),'Read More') or contains(text(),'View All') or contains(text(),'Show more')]")
//        );
//        return findFirstMatchingList(cands);
//    }
//
//    /* ---------- Helpers ---------- */
//
//    // find first visible element from multiple candidate locators
//    private WebElement findFirstVisible(List<By> locators) {
//        for (By by : locators) {
//            try {
//                List<WebElement> els = driver.findElements(by);
//                for (WebElement e : els) {
//                    if (e.isDisplayed()) return e;
//                }
//            } catch (Exception ignored) {}
//        }
//        throw new NoSuchElementException("No visible element found for candidates: " + locators);
//    }
//
//    // find first list matching
//    private List<WebElement> findFirstMatchingList(List<By> locators) {
//        for (By by : locators) {
//            try {
//                List<WebElement> found = driver.findElements(by);
//                if (found != null && !found.isEmpty()) return found;
//            } catch (Exception ignored) {}
//        }
//        return Collections.emptyList();
//    }
//
//    private WebElement findFirstVisibleWithin(WebElement root, List<By> locators) {
//        for (By by : locators) {
//            try {
//                List<WebElement> found = root.findElements(by);
//                for (WebElement e : found) {
//                    if (e.isDisplayed()) return e;
//                }
//            } catch (Exception ignored) {}
//        }
//        throw new NoSuchElementException("No visible child element found within root for candidates: " + locators);
//    }
//
//    public void scrollToBottom() {
//        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//        sleep(700);
//    }
//
//    public void clickUsingJS(WebElement el) {
//        js.executeScript("arguments[0].click();", el);
//        sleep(400);
//    }
//
//    public void openLinkInNewTab(WebElement link) {
//        js.executeScript("window.open(arguments[0].href, '_blank');", link);
//        sleep(400);
//    }
//
//    public void waitForStaleness(WebElement el, int seconds) {
//        new WebDriverWait(driver, Duration.ofSeconds(seconds))
//                .until(ExpectedConditions.stalenessOf(el));
//    }
//
//    private void sleep(long ms) {
//        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
//    }
//
//    public Set<String> currentWindowHandles() {
//        return driver.getWindowHandles();
//    }
//}
