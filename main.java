<!DOCTYPE html>
<html>
<head>
<title>Student CRUD App</title>
<script src="https://unpkg.com/react@18/umd
/react.development.js"></script>
<script src="https://unpkg.com/react- dom@18/umd/react- dom.development.js"></script>
<script src="https://unpkg.com/axios/dist/axio s.min.js"></script>
</head>
<body>
 
<div id="root"></div>

<script>
const { useState, useEffect } = React;

function App() {
const [students, setStudents] = useState([]);
const [name, setName] = useState(""); const [email, setEmail] = useState("");
const [course, setCourse] = useState("");

const API = "http://localhost:8080/students";

// Fetch students
const getStudents = () => { axios.get(API).then(res =>
setStudents(res.data));
};

useEffect(() => { getStudents();
}, []);

// Add student
const addStudent = () => { axios.post(API, { name, email,
course })
.then(() => { getStudents();
setName(""); setEmail(""); setCourse("");
});
};

// Delete student
const deleteStudent = (id) => {
 
axios.delete(API + "/" + id)
.then(() => getStudents());
};

return ( React.createElement("div", {},
React.createElement("h2", {}, "Student Management System"),

React.createElement("input", { placeholder: "Name",
value: name,
onChange: e => setName(e.target.value)
}),

React.createElement("input", { placeholder: "Email",
value: email,
onChange: e => setEmail(e.target.value)
}),

React.createElement("input", { placeholder: "Course", value: course,
onChange: e => setCourse(e.target.value)
}),

React.createElement("button", { onClick: addStudent }, "Add Student"),

React.createElement("ul", {}, students.map(s =>
React.createElement("li", {
key: s.id },
s.name + " | " + s.email + "
| " + s.course + " ",
 
React.createElement("button", {
onClick: () => deleteStudent(s.id)
}, "Delete")
)
)
)
)
);
}

ReactDOM.createRoot(document.getEle mentById("root")).render(React.createEl ement(App));
</script>

</body>
</html>
