import { useState } from "react";
import axios from "axios";
import './Display.css';
import { useEffect } from "react";


export default function Display(){
const[form, setForm]= useState({name:"", description:"", image:""})
const[error, setError]=useState("")
const[message,setMessage]=useState("")
const[items, setItems]=useState([]);
const [editId, setEditId] = useState(null);

const value = (e) =>{
    if(e.target.name === "image"){
setForm({...form, image: e.target.files[0]})
    }else{
setForm({...form, [e.target.name] : e.target.value})
    }
}

const submit = async(e) =>{
    e.preventDefault();

const data = new FormData();
data.append("name",form.name);
data.append("image",form.image);
data.append("description",form.description);
console.log(data);
 try {
    let response;

    if (editId) {
      response = await axios.put(
        `http://localhost:8080/api-item/item-update/${editId}`,
        data,
        {
          headers: {
            "Content-Type": "multipart/form-data",
          },
        }
      );
    } else {
      response = await axios.post(
        "http://localhost:8080/api-item/item-show",
        data,
        {
          headers: {
            "Content-Type": "multipart/form-data",
          },
        }
      );
    }

    setMessage(typeof response.data === "object" ? JSON.stringify(response.data) : response.data);
    setError("");
    setEditId(null); 
    setForm({name:"", description:"", image:""}); // clear form
    fetchItems();

  } catch (error) {
    setError(error.response?.data || "Error occurred");
    setMessage("");
  }
};

useEffect(() => {
  fetchItems();
}, []);

const fetchItems = async () => {
  try {
    const response = await axios.get(
      "http://localhost:8080/api-item/item-show"
    );
    setItems(response.data);
  } catch (error) {
    console.log(error);
  }
};

const deleteItem = async (id) => {
  try {
    await axios.delete(
      `http://localhost:8080/api-item/item-delete/${id}`
    );
    fetchItems();
  } catch (error) {
    console.log(error);
  }
};


const updateItem = (item) => {
  setForm({
    name: item.name,
    description: item.description,
    image: "" // reset file
  });
  setEditId(item.itemId);
};


return(
    

            <div className="whole">
            <div className="form">
            <form onSubmit={submit}>
                <input type="text" placeholder="enter your name" name="name" onChange={value} required/>
                   <input type="text" placeholder="enter the description" name="description" onChange={value} required/>
                       <input type="file" placeholder="enter the image" name="image" onChange={value} required/>
                  <button type="submit"> {editId ? "Update" : "Register"}</button>
            </form>
               {message && <p className="success">{message}</p>}
                {error && <p className="error">{error}</p>}
            </div>

            <div className="window">
<table>
         <thead>
      <tr>
        <th>Id</th>
        <th>Name</th>
        <th>Description</th>
        <th>Action</th>
      </tr>
    </thead>

    <tbody>
      {items.map((item, index) => (
        <tr key={item.itemId || index}>
          <td>{item.itemId}</td>
          <td>{item.name}</td>
          <td>{item.description}</td>
          <td>
            <button onClick={()=>{deleteItem(item.itemId)}}>Delete</button>
            <button onClick={()=>{updateItem(item)}}>Update</button>
          </td>
        </tr>
      ))}
    </tbody>
</table>
            </div>
            </div>
     
);

}