$(document).ready(function() {
  $('#content').summernote({
	height:400
  });
 }); 
 
 const postObject = {
	
	init: function(){
		
	const btnInsert = document.getElementById('btn-insert');
	const btnUpdate = document.getElementById('btn-update');
	const btnDelete = document.getElementById('btn-delete');

	  if(btnInsert){
		btnInsert.addEventListener('click',(e)=>{
			e.preventDefault();
			
			this.insertPost();
		})
 	 }
	 
	 if(btnUpdate){
		btnUpdate.addEventListener('click',(e)=>{
			e.preventDefault();
			
			this.updatePost();
		})
	 }
	 
	 if(btnDelete){
		btnDelete.addEventListener('click',(e)=>{
			e.preventDefault();
			
			this.deletePost();
		})
	 }
  },
  
	   insertPost: function(){
		const post = {
			title : document.getElementById('title').value,
			content : document.getElementById('content').value
		}
		
		fetch('/post',{
			method : 'POST',
			headers : {
				'Content-Type' : 'application/json; charset=UTF-8' 
			},
			body : JSON.stringify(post)
		}).then(response => response.json())
		.then(result => {
			alert(result.data);
			
			if(json.status == 400)
				return;
			
			window.location.href="/"; // 인덱스 페이지로 이동
		}).catch(error => {
			console.error('게시글 작성 중 오류 발생',error);
		})
  
	},
	
	updatePost : function(){
		const post = {
			id : document.getElementById('id').value,
			title : document.getElementById('title').value,
			content : document.getElementById('content').value
			
		}
		
		fetch('/post',{ // 응답
			method : 'PUT',
			headers : {
				'Content-Type' : 'application/json; charset=UTF-8' 
			},
			body : JSON.stringify(post) // 문자열로 변환
		}).then(response => response.json()) 
		.then(result => {
			alert(result.data);
			
			window.location.href="/";
		}).catch(error => {
		console.log('게시글 수정 중 오류 발생',error);
	})
		
		
	},
	
	deletePost : function(){
		const id = document.querySelector('.id').innerText; // 태그 자체가 들어있음(span에는 value가 없어서 못 뽑아냄)
		
		fetch(`/post/${id}`,{
			method:'DELETE',
			headers : {
				'Content-Type' : 'application/json; charset=UTF-8'
			}
			
		}).then(response => response.json())
		.then(result =>{
			alert(result.data);
			
			window.location.href="/";
		}).catch(error => {
			console.error("삭제 중 오류",error);
		})
	}
	
	
 }
 	
 
 postObject.init(); // 이걸해야 버튼에 심어짐