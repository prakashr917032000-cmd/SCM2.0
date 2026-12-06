console.log("contacts.js loaded");

const baseURL = "http://localhost:8081";

const viewContactModal = document.getElementById("view_contact_modal");

const options = {
    placement: "bottom-right",
    backdrop: "dynamic",
    backdropClasses: "bg-gray-900/50 fixed inset-0 z-40",
    closable: true,
    onHide: () => { console.log("modal is hidden"); },
    onShow: () => { console.log("modal is shown"); },
    onToggle: () => { console.log("modal toggled"); }
};

const instanceOptions = {
    id: "view_contact_modal",
    override: true,
};

const contactModal = new Modal(viewContactModal, options, instanceOptions);

function openContactModal() {
    contactModal.show();
}

function closeContactModal() {
    contactModal.hide();
}

async function loadContactdata(id) {
    console.log("Loading contact: " + id);
try{
    const data=await(
        await fetch(`${baseURL}/api/contacts/${id}`)
    ).json();
    console.log(data)
    document.querySelector("#contact_name").innerHTML=data.name;
     document.querySelector("#contact_email").innerHTML=data.email;
    openContactModal()
}
catch(error){
    console.log("Error:"+ error)
}


}
async function deleteContact(id) {
  Swal.fire({
    title: "Do you want to delete the contact?",
    icon: "warning",
    showCancelButton: true,
    confirmButtonText: "Delete",
    cancelButtonText: "Cancel",
    confirmButtonColor: "#6d28d9",
    cancelButtonColor: "#6b7280",
    customClass: {
      confirmButton: "swal-confirm-btn",
      cancelButton: "swal-cancel-btn",
    }
  }).then((result) => {
    if (result.isConfirmed) {
      const url = `${baseURL}/user/contacts/delete/` + id;
      window.location.replace(url);
    }
  });
}

// event listener for view buttons

