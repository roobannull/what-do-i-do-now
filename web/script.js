let noticeBox = document.getElementById("notice");
let checkBtn = document.getElementById("checkBtn");
let resultBox = document.getElementById("result");

checkBtn.onclick = async function () {
let text = noticeBox.value.trim();
if (text === "") {
resultBox.style.display = "block";
resultBox.textContent = "Please paste a notice first.";
return;
}
resultBox.style.display = "block";
resultBox.textContent = "Checking...";
let reply = await fetch("/check", {
method: "POST",
body: text
});
let answer = await reply.text();
resultBox.textContent = answer;
};
