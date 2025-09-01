<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Passbook</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<style>
.credit {
	background-color: #e7f9ef;
}

.debit {
	background-color: #fcebea;
}
</style>
</head>
<body class="bg-light">
	<!-- Navbar -->
	<nav class="navbar navbar-dark bg-dark mb-4">
		<div class="container-fluid">
			<span class="navbar-brand">🏦 Passbook</span> <a href="DashBoard.jsp"
				class="btn btn-light">⬅ Back</a>
		</div>
	</nav>
	<div class="container">
		<div class="d-flex justify-content-end p-3">
			<button class="btn btn-outline-primary me-2" onclick="downloadCSV()">📥
				CSV</button>
			<button class="btn btn-outline-danger" onclick="downloadPDF()">📄
				PDF</button>
		</div>
	</div>
	<div class="container">
		<!-- Filter Section -->
		<div class="row mb-4 g-3 align-items-end">
			<div class="col-md-3">
				<label class="form-label">From Date</label> <input type="date"
					class="form-control" id="fromDate">
			</div>
			<div class="col-md-3">
				<label class="form-label">To Date</label> <input type="date"
					class="form-control" id="toDate">
			</div>
			<div class="col-md-3">
				<label class="form-label">Search</label> <input type="text"
					class="form-control" id="searchBox"
					placeholder="Search description/type/amount">
			</div>
			<div class="col-md-3 text-end">
				<button class="btn btn-outline-secondary me-2"
					onclick="filterRows('all')">All</button>
				<button class="btn btn-success me-2" onclick="filterRows('credit')">Credit</button>
				<button class="btn btn-danger me-2" onclick="filterRows('debit')">Debit</button>
			</div>
		</div>
		<!-- Table -->
		<div class="table-responsive bg-white shadow-sm rounded">
			<table
				class="table table-bordered table-hover text-center align-middle"
				id="passbookTable">
				<thead class="table-dark">
					<tr>
						<th>Date</th>
						<th>Type</th>
						<th>Description</th>
						<th>Amount (₹)</th>
						<th>Balance After</th>
					</tr>
				</thead>
				<tbody id="passbookBody">
					<c:forEach var="entry" items="${passbookEntries}">
						<tr class="${entry.transactionType}">
							<td>${entry.entryTime}</td>
							<td><span
								class="badge bg-${entry.transactionType == 'credit' ? 'success' : 'danger'} text-uppercase">
									${entry.transactionType} </span></td>
							<td>${entry.description}</td>
							<td><strong>${entry.amount}</strong></td>
							<td><strong>${entry.balanceAfterTxn}</strong></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
		<c:if test="${empty passbookEntries}">
			<div class="alert alert-warning text-center mt-4">No records
				found.</div>
		</c:if>
	</div>
	<!-- JS + PDF library -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	<script
		src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>
	<script>
		const searchInput = document.getElementById("searchBox");
		const fromDateInput = document.getElementById("fromDate");
		const toDateInput = document.getElementById("toDate");
		const rows = document.querySelectorAll("#passbookBody tr"); // General Filter Function function applyFilters() { const searchValue = searchInput.value.toLowerCase(); const fromDate = new Date(fromDateInput.value); const toDate = new Date(toDateInput.value); rows.forEach(row => { const date = new Date(row.cells[0].innerText.trim()); const type = row.classList.contains("credit") ? "credit" : "debit"; const desc = row.cells[2].innerText.toLowerCase(); const amount = row.cells[3].innerText.toLowerCase(); let visible = true; if (fromDateInput.value && date < fromDate) visible = false; if (toDateInput.value && date > toDate) visible = false; if (searchValue && !(desc.includes(searchValue) || type.includes(searchValue) || amount.includes(searchValue))) visible = false; row.style.display = visible ? "" : "none"; }); } // Event listeners searchInput.addEventListener("keyup", applyFilters); fromDateInput.addEventListener("change", applyFilters); toDateInput.addEventListener("change", applyFilters); // Filter by transaction type function filterRows(type) { searchInput.value = ""; fromDateInput.value = ""; toDateInput.value = ""; rows.forEach(row => { if (type === "all") { row.style.display = ""; } else { row.style.display = row.classList.contains(type) ? "" : "none"; } }); } // CSV Export function downloadCSV() { let csv = "Date,Type,Description,Amount,Balance\n"; rows.forEach(row => { if (row.style.display !== "none") { const data = Array.from(row.cells).map(td => "${td.innerText}").join(","); csv += data + "\n"; } }); const blob = new Blob([csv], {type: 'text/csv'}); const url = window.URL.createObjectURL(blob); const a = document.createElement("a"); a.href = url; a.download = "passbook.csv"; a.click(); window.URL.revokeObjectURL(url); } // PDF Export async function downloadPDF() { const { jsPDF } = window.jspdf; const doc = new jsPDF(); doc.setFontSize(14); doc.text("Passbook Summary", 14, 15); let y = 25; doc.setFontSize(10); doc.text("Date", 10, y); doc.text("Type", 50, y); doc.text("Description", 80, y); doc.text("Amount", 140, y); doc.text("Balance", 170, y); y += 5; rows.forEach(row => { if (row.style.display !== "none") { const cells = row.cells; doc.text(cells[0].innerText, 10, y); doc.text(cells[1].innerText.trim(), 50, y); doc.text(cells[2].innerText, 80, y); doc.text(cells[3].innerText, 140, y); doc.text(cells[4].innerText, 170, y); y += 7; if (y > 280) { doc.addPage(); y = 15; } } }); doc.save("passbook.pdf"); }
	</script>
</body>
</html>