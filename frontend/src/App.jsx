
import './App.css'
import {useEffect, useState } from "react";



function App() {
  const [users,setUsers] = useState([]);
    const url ="http://localhost:8082/api/users";

    useEffect (()=>{
        fetch(url)
            .then(response =>response.json())
            .then(data => {
                setUsers(data);
            })

        },[]);

  return (
    <>
      <h1> React frontend</h1>
        <table className="table">
            <thead>
            <tr>
                <th>Id</th>
                <th>Name</th>
                <th>Email</th>
                <th>Active</th>
            </tr>
            </thead>
            <tbody>
            {
                users.map(user => (
                    <tr key = {user.id}>
                        <td>{user.id}</td>
                        <td>{user.name}</td>
                        <td>{user.email}</td>
                        <td>{user.active ? 'Active' : 'Inactive'}</td>
                    </tr>))
            }
            </tbody>
        </table>
    </>
  )
}

export default App
