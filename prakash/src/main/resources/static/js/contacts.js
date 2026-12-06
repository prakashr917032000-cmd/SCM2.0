console.log("contacts")

const viewContactModal=document.getElementById("view_contact_modal");


// options with default value
const options={
    placement='button-right',
    backdrop:'dynamic',
    backdropClasses:'bg-gray-900/50 fixed inset-0 z-40',
    closable:true,
    onHide:()=>{
        console.log('model is hidden');
    },
    onShow:()=>{
        console.log('modal is shown');
    },
    onToggle:()=>{
        console.log('modal has been toggled')
    }
}

// instance options object
const instanceOptions={
    id:"view_contact_modal",
    override:true,
}

const contactModal=new Model(viewContactModal,options,instanceOptions)


function openContactModal(){
    conatactModal.show()
}