const userObject = {
	
	init: function(){
		const btnSave = document.getElementById('btn-save');
		const btnModify = document.getElementById('btn-modify');
		const btnDelete = document.getElementById('btn-delete');
		
		if(btnSave){
			btnSave.addEventListener('click',(e)=>{
				e.preventDefault(); // 기본동작 막기
				
				this.insertUser(); // 밑에 함수 실행
			})
		}
		if (btnModify){
			btnModify.addEventListener('click',(e)=>{
				e.preventDefault();
				this.updateUser();
			})
		}
		if(btnDelete){
			btnDelete.addEventListener('click',(e)=>{
				e.preventDefault();
				this.deleteUser();
			})
		}
	},
	
	insertUser: function(){
		const user = {
			username : document.getElementById("username").value,
			password : document.getElementById("password").value, 
			email : document.getElementById("email").value
		}
		
		fetch('/auth/join', { // 리액트에서는 http부터 써야함
			method : 'POST',
			headers : {
				'Content-Type' : 'application/json; charset=UTF-8' // 기본값이라 안 넣어도 됨
			},
			body : JSON.stringify(user) // 변환
		}).then(response => response.json())
		.then(json => {
			
			alert(json.data);
			
			if(json.status == 400)
				return;
			
			window.location.href="/"; // 페이지 이동
		}).catch(error => {
			console.error('회원가입 중 오류 발생',error);
		})
	},
	
	
	updateUser : function(){
		const user = {
			id : document.getElementById('id').value,
			username : document.getElementById('username').value,
			password : document.getElementById('password').value,
			email : document.getElementById('email').value
		}
		
		fetch('/auth/info',{
			method : 'POST',
			headers : {
				'Content-Type' : 'application/json; charset=UTF-8'
			} ,
			body : JSON.stringify(user)
		}).then(response => response.json())
		.then(result => {
			// 이 부분은 서버 완성 후 작업
			alert(result.data);
			
			window.location.href="/auth/info";
		}).catch(error => {
			console.log('수정 요청 중 오류 발생',error);
		})
	},
	
	deleteUser:function(){
		const id = document.getElementById('id').value;
		
		fetch(`/auth/user?id=${id}`,{
			method:'DELETE'
		}).then(response => response.json())
		.then (result => {
			alert(result.data);
			
			window.location.href="/";
		}).catch(error => {
			console.error("탈퇴 처리 중 오류",error);
		})
	} 

}

userObject.init();