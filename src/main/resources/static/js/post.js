$(document).ready(function() {
  $('#content').summernote({
	height:400
  });
 }); 
 
 const postObject = {
	
	init: function(){
		
	const btnInsert = document.getElementById('btn-insert');

	  if(btnInsert){
		btnInsert.addEventListener('click',(e)=>{
			e.preventDefault();
			
			this.insertPost();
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
  
	}
 }
 postObject.init(); // 이걸해야 버튼에 심어짐