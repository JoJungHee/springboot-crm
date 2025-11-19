// top.html
document.addEventListener("DOMContentLoaded", function() {
	// 상단 : 차량구분별 조회
	const s_category = document.getElementById("s-category");
	s_category.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=category&keyword=" + s_value;
	});
	
	// 상단 : 제조회사별 조회
	const s_company = document.getElementById("s-company");
	s_company.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=company&keyword=" + s_value;
	});
	
	// 상단 : 연료타입별 조회
	const s_fuelType = document.getElementById("s-fuelType");
	s_fuelType.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=fuelType&keyword=" + s_value;
	});
	
	// 메뉴 변경
	const menu_img = document.getElementById("menu-img");
	menu_img.addEventListener("mouseover", function(e) {
		menu_img.src = "/CarSale/icons/menu2.png";
	})
	menu_img.addEventListener("mouseout", function(e) {
		menu_img.src = "/CarSale/icons/menu2.png";
	});
});


