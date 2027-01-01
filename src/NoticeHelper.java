import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NoticeHelper {
public static String makeChecklist(String text) {
String date = findDate(text);
String fee = findFee(text);
String action = findAction(text);
StringBuilder result = new StringBuilder();
result.append("Your simple checklist:\n\n");
if (!action.equals("")) {
result.append("[ ] ").append(action).append("\n");
}
if (!fee.equals("")) {
result.append("[ ] Amount: ").append(fee).append("\n");
}
if (!date.equals("")) {
result.append("[ ] Last date: ").append(date).append("\n");
}
if (action.equals("") && fee.equals("") && date.equals("")) {
result.append("[ ] Read the notice one more time slowly.\n");
result.append("[ ] Ask your teacher or office if you are not sure.\n");
} else {
result.append("[ ] Keep a photo or copy after finishing.\n");
}
return result.toString();
}
static String findDate(String text) {
Pattern pattern = Pattern.compile("\\d{1,2}[-/]\\d{1,2}[-/]\\d{2,4}");
Matcher matcher = pattern.matcher(text);
if (matcher.find()) {
return matcher.group();
}
Pattern monthPattern = Pattern.compile("\\d{1,2}(st|nd|rd|th)?\\s+(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)[a-z]*\\s+\\d{4}", Pattern.CASE_INSENSITIVE);
Matcher monthMatcher = monthPattern.matcher(text);
if (monthMatcher.find()) {
return monthMatcher.group();
}
Pattern monthFirstPattern = Pattern.compile("(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)[a-z]*\\s+\\d{1,2}(st|nd|rd|th)?,?\\s+\\d{4}", Pattern.CASE_INSENSITIVE);
Matcher monthFirstMatcher = monthFirstPattern.matcher(text);
if (monthFirstMatcher.find()) {
return monthFirstMatcher.group();
}
return "";
}
static String findFee(String text) {
Pattern pattern = Pattern.compile("(Rs\\.?|INR|₹)\\s*[0-9,]+(\\.[0-9]{1,2})?", Pattern.CASE_INSENSITIVE);
Matcher matcher = pattern.matcher(text);
if (matcher.find()) {
return matcher.group();
}
Pattern feePattern = Pattern.compile("([0-9,]+(\\.[0-9]{1,2})?)\\s*(rupees|rs)", Pattern.CASE_INSENSITIVE);
Matcher feeMatcher = feePattern.matcher(text);
if (feeMatcher.find()) {
return "Rs. " + feeMatcher.group(1);
}
return "";
}
static String findAction(String text) {
String lower = text.toLowerCase();
if (lower.contains("pay")) {
return "Pay the fee";
}
if (lower.contains("submit")) {
return "Submit the form or document";
}
if (lower.contains("bring")) {
return "Bring the asked items";
}
if (lower.contains("apply")) {
return "Apply for it";
}
if (lower.contains("register")) {
return "Register your name";
}
if (lower.contains("attend")) {
return "Attend on time";
}
return "";
}
}
