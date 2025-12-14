function showCourses(){
    fetch("http://localhost:8080/api/courses")
    .then((response) => response.json())
    .then((courses) => {
        const dataTable = document.getElementById("coursetable");

        courses.forEach(course => {
            var row = `<tr>
            <td>${course.id}</td>
            <td>${course.name}</td>
            <td>${course.trainer}</td>
            <td>${course.durationInWeeks}</td>
            </tr>`;

            dataTable.innerHTML += row;
        });
    })
    .catch((error) => console.error('Error fetching courses:', error));
}

function showEnrolledStudents(){
    fetch("http://localhost:8080/api/courses/enrolled")
    .then((response) => response.json())
    .then((students) => {
        const dataTable = document.getElementById("enrolledtable");

        students.forEach(student => {
            var row = `<tr>
            <td>${student.name}</td>
            <td>${student.emailId}</td>
          <td>${student.course.id}</td>
            </tr>`;

            dataTable.innerHTML += row;
        });
    })
    .catch((error) => console.error('Error fetching students:', error));
}