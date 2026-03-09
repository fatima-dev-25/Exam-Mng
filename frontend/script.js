const api="http://localhost:8080/exams"

async function addExam(){

let subject=document.getElementById("subject").value
let date=document.getElementById("date").value
let marks=document.getElementById("marks").value

let data={
subjectName:subject,
examDate:date,
maxMarks:marks,
examStatus:"Scheduled"
}

await fetch(api,{
method:"POST",
headers:{"Content-Type":"application/json"},
body:JSON.stringify(data)
})

loadExams()
}

async function loadExams(){

let res=await fetch(api)
let exams=await res.json()

let table=""

exams.forEach(e=>{

table+=`
<tr ${e.examStatus=="Completed" ? 'style="background:lightgreen"' : ''}>
<td>${e.examId}</td>
<td>${e.subjectName}</td>
<td>${e.examDate}</td>
<td>${e.maxMarks}</td>
<td>${e.examStatus}</td>
<td><button onclick="deleteExam(${e.examId})">Delete</button></td>
</tr>
`

})

document.querySelector("#examTable tbody").innerHTML=table
}

async function deleteExam(id){

await fetch(api+"/"+id,{method:"DELETE"})
loadExams()

}

loadExams()