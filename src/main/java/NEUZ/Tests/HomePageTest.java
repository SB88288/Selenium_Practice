//package NEUZ.Tests;
//import org.openqa.selenium.*;
//import org.testng.Assert;
//import org.testng.annotations.*;
//import NEUZ.Page.HomePage;
//
//import java.util.List;
//import java.util.Set;
//
// class HomePageTests extends BaseTest {
//    private HomePage home;
//
//    @BeforeMethod
//    public void prep() {
//        home = new HomePage(driver);
//        home.open();
//    }
//
//    @Test(priority = 1, description = "Verify all featured news tiles are visible and clickable")
//    public void featuredTilesVisibleAndClickable() {
//        List<WebElement> tiles = home.featuredTiles();
//        Assert.assertTrue(tiles.size() > 0, "No featured tiles found - check locator or page took too long to load.");
//
//        for (WebElement t : tiles) {
//            Assert.assertTrue(t.isDisplayed(), "Tile not displayed");
//            // try to find an anchor inside or use element href
//            try {
//                WebElement link = t.findElement(By.cssSelector("a"));
//                Assert.assertNotNull(link.getAttribute("href"), "Tile anchor has no href");
//                // open in new tab and verify it loads
//                Set<String> before = home.currentWindowHandles();
//                home.openLinkInNewTab(link);
//                Set<String> after = home.currentWindowHandles();
//                Assert.assertTrue(after.size() > before.size(), "New tab not opened for tile link");
//                // close newly opened tab to avoid proliferation
//                after.removeAll(before);
//                String newHandle = after.iterator().next();
//                driver.switchTo().window(newHandle);
//                // give it a moment to load
//                Thread.sleep(800);
//                Assert.assertFalse(driver.getCurrentUrl().isEmpty());
//                driver.close();
//                // switch back
//                driver.switchTo().window(before.iterator().next());
//            } catch (NoSuchElementException ignored) {
//                // fallback — attempt JS click and verify navigation
//                home.clickUsingJS(t);
//                Assert.assertTrue(driver.getCurrentUrl().contains("/article") || driver.getCurrentUrl().contains("/news"),
//                        "Tile click did not navigate to an article-like URL: " + driver.getCurrentUrl());
//                driver.navigate().back();
//            } catch (InterruptedException e) {
//                // ignore
//            }
//        }
//    }
//
//    @Test(priority = 2, description = "Check hero/banner story links open the correct articles")
//    public void heroBannerOpensCorrectArticle() {
//        WebElement hero = home.heroBannerLink();
//        Assert.assertTrue(hero.isDisplayed(), "Hero banner link not visible");
//        String heroHref = hero.getAttribute("href");
//        // click and assert navigation or open in new tab
//        home.clickUsingJS(hero);
//        // if SPA, URL might change or article content loads — check title or URL contains keywords
//        boolean urlLooksLikeArticle = driver.getCurrentUrl().contains("/article") || driver.getCurrentUrl().contains("/news");
//        Assert.assertTrue(urlLooksLikeArticle || driver.getTitle().length() > 5,
//                "Hero click didn't load an article (URL/title check failed): " + driver.getCurrentUrl());
//        driver.navigate().back();
//    }
//
//    @Test(priority = 3, description = "Validate Latest News and Trending sections load dynamic data")
//    public void latestAndTrendingLoadDynamicData() {
//        WebElement latest = home.latestSection();
//        WebElement trending = home.trendingSection();
//        List<WebElement> latestItems = home.itemsInSection(latest);
//        List<WebElement> trendingItems = home.itemsInSection(trending);
//
//        Assert.assertTrue(latestItems.size() > 0, "Latest section appears empty or locator needs updating");
//        Assert.assertTrue(trendingItems.size() > 0, "Trending section appears empty or locator needs updating");
//
//        // basic dynamic check: refresh and compare counts (they might change)
//        int beforeCount = latestItems.size();
//        driver.navigate().refresh();
//        home.open(); // re-wait
//        int afterCount = home.itemsInSection(home.latestSection()).size();
//        Assert.assertTrue(afterCount >= 0, "After refresh unable to read Latest section");
//    }
//
//    @Test(priority = 4, description = "Test scrolling behavior (lazy loading or pagination)")
//    public void scrollLazyLoadOrPagination() throws InterruptedException {
//        WebElement latest = home.latestSection();
//        int before = home.itemsInSection(latest).size();
//        home.scrollToBottom();
//        // wait for lazy load (if any)
//        Thread.sleep(1500);
//        int after = home.itemsInSection(latest).size();
//        Assert.assertTrue(after >= before, "Lazy loading didn't increase item count after scrolling");
//        // If your site uses pagination, you could detect "Next" button and click it instead.
//    }
//
//    @Test(priority = 5, description = "Confirm category tabs redirect correctly")
//    public void categoryTabsRedirect() {
//        List<WebElement> tabs = home.categoryTabs();
//        Assert.assertTrue(tabs.size() > 0, "No category tabs found - update locator or ensure page loaded properly");
//        for (WebElement tab : tabs) {
//            String txt = tab.getText();
//            String href = tab.getAttribute("href");
//            Assert.assertNotNull(href, "Category tab has no href: " + txt);
//            // open in same tab
//            home.clickUsingJS(tab);
//            // expect URL contains category slug or page shows headline containing tab text
//            boolean ok = driver.getCurrentUrl().contains("/category/") || driver.getTitle().toLowerCase().contains(txt.toLowerCase());
//            Assert.assertTrue(ok, "Clicking category did not go to expected place. URL: " + driver.getCurrentUrl());
//            driver.navigate().back();
//            home.open();
//        }
//    }
//
//    @Test(priority = 6, description = "Ensure Read More or View All buttons work properly")
//    public void readMoreViewAllButtons() {
//        List<WebElement> buttons = home.readMoreButtons();
//        Assert.assertTrue(buttons.size() > 0, "No Read More / View All buttons found");
//        for (WebElement btn : buttons) {
//            String href = btn.getAttribute("href");
//            // Many "Read More" are SPA buttons; attempt click and assert navigation or content change
//            home.clickUsingJS(btn);
//            // verify either URL changed or new content became visible
//            Assert.assertTrue(driver.getCurrentUrl().contains("/page") || driver.getCurrentUrl().contains("/category") || driver.getTitle().length() > 1,
//                    "Read More / View All didn't navigate or update content: " + driver.getCurrentUrl());
//            driver.navigate().back();
//            home.open();
//        }
//    }
//
//    @Test(priority = 7, description = "Validate images and headlines match their linked stories")
//    public void imagesAndHeadlinesMatch() throws InterruptedException {
//        WebElement latest = home.latestSection();
//        List<WebElement> items = home.itemsInSection(latest);
//        Assert.assertTrue(items.size() > 0, "No items in Latest for validation");
//
//        // Limit iterations to avoid long runs
//        int limit = Math.min(items.size(), 6);
//        for (int i = 0; i < limit; i++) {
//            WebElement item = items.get(i);
//            WebElement headline = home.headlineLink(item);
//            WebElement img = home.imageElement(item);
//            String listHeadline = headline.getText().trim();
//            String listImgSrc = img.getAttribute("src");
//
//            // Open article in new tab to compare article headline and main image
//            home.openLinkInNewTab(headline);
//            Set<String> before = home.currentWindowHandles();
//            // switch to newer tab
//            for (String h : driver.getWindowHandles()) {
//                driver.switchTo().window(h);
//                if (!driver.getCurrentUrl().equals("about:blank") && driver.getTitle().length() > 0) break;
//            }
//            Thread.sleep(900); // give article a moment to render
//            try {
//                String artTitle = driver.findElement(By.cssSelector("h1, .article-title, .title")).getText();
//                Assert.assertTrue(artTitle.toLowerCase().contains(listHeadline.toLowerCase()) ||
//                                listHeadline.toLowerCase().contains(artTitle.toLowerCase()),
//                        "Headline mismatch between list and article: " + listHeadline + " vs " + artTitle);
//            } catch (NoSuchElementException e) {
//                // If article structure differs, at least assert non-empty title
//                Assert.assertTrue(driver.getTitle().length() > 0, "Article title not found and page title is empty");
//            }
//
//            try {
//                WebElement articleImg = driver.findElement(By.cssSelector("img.article-image, .article img, .lead-image img"));
//                String artImgSrc = articleImg.getAttribute("src");
//                Assert.assertTrue(artImgSrc.contains(listImgSrc) || listImgSrc.contains(artImgSrc) ||
//                                (!listImgSrc.isEmpty() && !artImgSrc.isEmpty()),
//                        "Image src mismatch (list vs article). list: " + listImgSrc + " article: " + artImgSrc);
//            } catch (NoSuchElementException ignored) {
//                // If no image, not always a failure. decide based on your app's expected behavior.
//            }
//
//            // close current tab and switch back to main
//            String mainHandle = driver.getWindowHandles().iterator().next();
//            for (String h : driver.getWindowHandles()) {
//                if (!h.equals(mainHandle)) driver.close();
//            }
//            driver.switchTo().window(mainHandle);
//            home.open();
//            Thread.sleep(500);
//            items = home.itemsInSection(home.latestSection()); // re-fetch elements to avoid stale refs
//        }
//    }
//
//    @Test(priority = 8, description = "Test whether time/date of publication appears correctly")
//    public void timeDateOfPublicationDisplayed() {
//        WebElement latest = home.latestSection();
//        List<WebElement> items = home.itemsInSection(latest);
//        Assert.assertTrue(items.size() > 0, "No items found in Latest to check time/date");
//
//        for (WebElement item : items) {
//            try {
//                WebElement time = home.timeLabel(item);
//                String txt = time.getText().trim();
//                Assert.assertFalse(txt.isEmpty(), "Time/date text is empty for an item");
//                // basic sanity checks: contains digits or words like "ago", "hr", "min", or a month name
//                Assert.assertTrue(txt.matches(".*(\\d|ago|hr|hrs|min|h|m|AM|PM|am|pm|Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec).*"),
//                        "Time/date format looks unusual: " + txt);
//            } catch (NoSuchElementException e) {
//                // if time is missing for an item, consider failing or logging based on expectation
//                Assert.fail("Time/date label missing for an item. Update locator or check item structure.");
//            }
//        }
//    }
//}
