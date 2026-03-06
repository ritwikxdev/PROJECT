// ============= STATE & STORAGE =============
const DEFAULT_BOOKS = [
  { title: "CLEAN CODE", author: "ROBERT C. MARTIN", status: "Available", issuedTo: null, tags: ["Programming"] },
  { title: "ATOMIC HABITS", author: "JAMES CLEAR", status: "Available", issuedTo: null, tags: ["Self-Help"] },
  { title: "THE GREAT GATSBY", author: "F. SCOTT FITZGERALD", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "SAPIENS: A BRIEF HISTORY OF HUMANKIND", author: "YUVAL NOAH HARARI", status: "Available", issuedTo: null, tags: ["History"] },
  { title: "TO KILL A MOCKINGBIRD", author: "HARPER LEE", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE PRAGMATIC PROGRAMMER", author: "ANDREW HUNT & DAVID THOMAS", status: "Available", issuedTo: null, tags: ["Programming"] },
  { title: "THINKING, FAST AND SLOW", author: "DANIEL KAHNEMAN", status: "Available", issuedTo: null, tags: ["Psychology"] },
  { title: "1984", author: "GEORGE ORWELL", status: "Available", issuedTo: null, tags: ["Fiction", "Dystopia"] },
  { title: "DEEP WORK", author: "CAL NEWPORT", status: "Available", issuedTo: null, tags: ["Productivity"] },
  { title: "THE ALCHEMIST", author: "PAULO COELHO", status: "Available", issuedTo: null, tags: ["Fiction"] },
  { title: "HARRY POTTER AND THE PHILOSOPHER'S STONE", author: "J.K. ROWLING", status: "Available", issuedTo: null, tags: ["Fiction", "Fantasy"] },
  { title: "THE LORD OF THE RINGS", author: "J.R.R. TOLKIEN", status: "Available", issuedTo: null, tags: ["Fiction", "Fantasy"] },
  { title: "PRIDE AND PREJUDICE", author: "JANE AUSTEN", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE CATCHER IN THE RYE", author: "J.D. SALINGER", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "BRAVE NEW WORLD", author: "ALDOUS HUXLEY", status: "Available", issuedTo: null, tags: ["Fiction", "Dystopia"] },
  { title: "THE HITCHHIKER'S GUIDE TO THE GALAXY", author: "DOUGLAS ADAMS", status: "Available", issuedTo: null, tags: ["Fiction", "Sci-Fi"] },
  { title: "CRIME AND PUNISHMENT", author: "FYODOR DOSTOEVSKY", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE LITTLE PRINCE", author: "ANTOINE DE SAINT-EXUPERY", status: "Available", issuedTo: null, tags: ["Fiction"] },
  { title: "ANIMAL FARM", author: "GEORGE ORWELL", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE DA VINCI CODE", author: "DAN BROWN", status: "Available", issuedTo: null, tags: ["Fiction", "Thriller"] },
  { title: "THE HUNGER GAMES", author: "SUZANNE COLLINS", status: "Available", issuedTo: null, tags: ["Fiction", "Dystopia"] },
  { title: "DON QUIXOTE", author: "MIGUEL DE CERVANTES", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "WAR AND PEACE", author: "LEO TOLSTOY", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE ODYSSEY", author: "HOMER", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "MOBY-DICK", author: "HERMAN MELVILLE", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE DIVINE COMEDY", author: "DANTE ALIGHIERI", status: "Available", issuedTo: null, tags: ["Classic", "Poetry"] },
  { title: "HAMLET", author: "WILLIAM SHAKESPEARE", status: "Available", issuedTo: null, tags: ["Classic", "Drama"] },
  { title: "FRANKENSTEIN", author: "MARY SHELLEY", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "DRACULA", author: "BRAM STOKER", status: "Available", issuedTo: null, tags: ["Fiction", "Horror"] },
  { title: "JANE EYRE", author: "CHARLOTTE BRONTE", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "WUTHERING HEIGHTS", author: "EMILY BRONTE", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE COUNT OF MONTE CRISTO", author: "ALEXANDRE DUMAS", status: "Available", issuedTo: null, tags: ["Fiction", "Adventure"] },
  { title: "LES MISERABLES", author: "VICTOR HUGO", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "ANNA KARENINA", author: "LEO TOLSTOY", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE BROTHERS KARAMAZOV", author: "FYODOR DOSTOEVSKY", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "MEDITATIONS", author: "MARCUS AURELIUS", status: "Available", issuedTo: null, tags: ["Philosophy"] },
  { title: "THE ART OF WAR", author: "SUN TZU", status: "Available", issuedTo: null, tags: ["Philosophy", "Strategy"] },
  { title: "THE REPUBLIC", author: "PLATO", status: "Available", issuedTo: null, tags: ["Philosophy", "Classic"] },
  { title: "NICOMACHEAN ETHICS", author: "ARISTOTLE", status: "Available", issuedTo: null, tags: ["Philosophy"] },
  { title: "THUS SPOKE ZARATHUSTRA", author: "FRIEDRICH NIETZSCHE", status: "Available", issuedTo: null, tags: ["Philosophy"] },
  { title: "BEING AND TIME", author: "MARTIN HEIDEGGER", status: "Available", issuedTo: null, tags: ["Philosophy"] },
  { title: "A BRIEF HISTORY OF TIME", author: "STEPHEN HAWKING", status: "Available", issuedTo: null, tags: ["Science"] },
  { title: "THE SELFISH GENE", author: "RICHARD DAWKINS", status: "Available", issuedTo: null, tags: ["Science", "Biology"] },
  { title: "COSMOS", author: "CARL SAGAN", status: "Available", issuedTo: null, tags: ["Science", "Astronomy"] },
  { title: "THE ORIGIN OF SPECIES", author: "CHARLES DARWIN", status: "Available", issuedTo: null, tags: ["Science", "Biology"] },
  { title: "RELATIVITY: THE SPECIAL AND GENERAL THEORY", author: "ALBERT EINSTEIN", status: "Available", issuedTo: null, tags: ["Science", "Physics"] },
  { title: "THE DOUBLE HELIX", author: "JAMES D. WATSON", status: "Available", issuedTo: null, tags: ["Science", "Biology"] },
  { title: "SURELY YOU'RE JOKING, MR. FEYNMAN!", author: "RICHARD P. FEYNMAN", status: "Available", issuedTo: null, tags: ["Science"] },
  { title: "THE POWER OF NOW", author: "ECKHART TOLLE", status: "Available", issuedTo: null, tags: ["Self-Help"] },
  { title: "MAN'S SEARCH FOR MEANING", author: "VIKTOR E. FRANKL", status: "Available", issuedTo: null, tags: ["Self-Help", "Psychology"] },
  { title: "HOW TO WIN FRIENDS AND INFLUENCE PEOPLE", author: "DALE CARNEGIE", status: "Available", issuedTo: null, tags: ["Self-Help"] },
  { title: "RICH DAD POOR DAD", author: "ROBERT T. KIYOSAKI", status: "Available", issuedTo: null, tags: ["Finance"] },
  { title: "THE INTELLIGENT INVESTOR", author: "BENJAMIN GRAHAM", status: "Available", issuedTo: null, tags: ["Finance"] },
  { title: "ZERO TO ONE", author: "PETER THIEL", status: "Available", issuedTo: null, tags: ["Business"] },
  { title: "STEVE JOBS", author: "WALTER ISAACSON", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "ELON MUSK", author: "WALTER ISAACSON", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "LONG WALK TO FREEDOM", author: "NELSON MANDELA", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "THE DIARY OF A YOUNG GIRL", author: "ANNE FRANK", status: "Available", issuedTo: null, tags: ["Biography", "History"] },
  { title: "EDUCATED", author: "TARA WESTOVER", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "BECOMING", author: "MICHELLE OBAMA", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "THE STORY OF MY EXPERIMENTS WITH TRUTH", author: "MAHATMA GANDHI", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "WINGS OF FIRE", author: "A.P.J. ABDUL KALAM", status: "Available", issuedTo: null, tags: ["Biography"] },
  { title: "THE DISCOVERY OF INDIA", author: "JAWAHARLAL NEHRU", status: "Available", issuedTo: null, tags: ["History"] },
  { title: "INDIA AFTER GANDHI", author: "RAMACHANDRA GUHA", status: "Available", issuedTo: null, tags: ["History"] },
  { title: "GUNS, GERMS, AND STEEL", author: "JARED DIAMOND", status: "Available", issuedTo: null, tags: ["History"] },
  { title: "THE SILK ROADS", author: "PETER FRANKOPAN", status: "Available", issuedTo: null, tags: ["History"] },
  { title: "HOMO DEUS", author: "YUVAL NOAH HARARI", status: "Available", issuedTo: null, tags: ["History", "Non-Fiction"] },
  { title: "21 LESSONS FOR THE 21ST CENTURY", author: "YUVAL NOAH HARARI", status: "Available", issuedTo: null, tags: ["Non-Fiction"] },
  { title: "THE LEAN STARTUP", author: "ERIC RIES", status: "Available", issuedTo: null, tags: ["Business"] },
  { title: "GOOD TO GREAT", author: "JIM COLLINS", status: "Available", issuedTo: null, tags: ["Business"] },
  { title: "THE INNOVATOR'S DILEMMA", author: "CLAYTON M. CHRISTENSEN", status: "Available", issuedTo: null, tags: ["Business"] },
  { title: "THINKING IN SYSTEMS", author: "DONELLA H. MEADOWS", status: "Available", issuedTo: null, tags: ["Science", "Systems"] },
  { title: "THE STRUCTURE OF SCIENTIFIC REVOLUTIONS", author: "THOMAS S. KUHN", status: "Available", issuedTo: null, tags: ["Science", "Philosophy"] },
  { title: "INTRODUCTION TO ALGORITHMS", author: "CORMEN, LEISERSON, RIVEST & STEIN", status: "Available", issuedTo: null, tags: ["Programming", "CS"] },
  { title: "DESIGN PATTERNS", author: "GANG OF FOUR", status: "Available", issuedTo: null, tags: ["Programming"] },
  { title: "THE MYTHICAL MAN-MONTH", author: "FREDERICK P. BROOKS JR.", status: "Available", issuedTo: null, tags: ["Programming"] },
  { title: "CODE COMPLETE", author: "STEVE MCCONNELL", status: "Available", issuedTo: null, tags: ["Programming"] },
  { title: "STRUCTURE AND INTERPRETATION OF COMPUTER PROGRAMS", author: "ABELSON & SUSSMAN", status: "Available", issuedTo: null, tags: ["Programming", "CS"] },
  { title: "THE ART OF COMPUTER PROGRAMMING", author: "DONALD E. KNUTH", status: "Available", issuedTo: null, tags: ["Programming", "CS"] },
  { title: "COMPILERS: PRINCIPLES, TECHNIQUES, AND TOOLS", author: "AHO, LAM, SETHI & ULLMAN", status: "Available", issuedTo: null, tags: ["CS"] },
  { title: "OPERATING SYSTEM CONCEPTS", author: "SILBERSCHATZ, GALVIN & GAGNE", status: "Available", issuedTo: null, tags: ["CS"] },
  { title: "COMPUTER NETWORKS", author: "ANDREW S. TANENBAUM", status: "Available", issuedTo: null, tags: ["CS", "Networking"] },
  { title: "DATABASE SYSTEM CONCEPTS", author: "SILBERSCHATZ, KORTH & SUDARSHAN", status: "Available", issuedTo: null, tags: ["CS", "Database"] },
  { title: "ARTIFICIAL INTELLIGENCE: A MODERN APPROACH", author: "RUSSELL & NORVIG", status: "Available", issuedTo: null, tags: ["CS", "AI"] },
  { title: "DEEP LEARNING", author: "IAN GOODFELLOW, YOSHUA BENGIO & AARON COURVILLE", status: "Available", issuedTo: null, tags: ["CS", "AI"] },
  { title: "THE MASTER ALGORITHM", author: "PEDRO DOMINGOS", status: "Available", issuedTo: null, tags: ["CS", "AI"] },
  { title: "SUPERINTELLIGENCE", author: "NICK BOSTROM", status: "Available", issuedTo: null, tags: ["CS", "AI"] },
  { title: "THE HUNDRED-PAGE MACHINE LEARNING BOOK", author: "ANDRIY BURKOV", status: "Available", issuedTo: null, tags: ["CS", "AI"] },
  { title: "CRACKING THE CODING INTERVIEW", author: "GAYLE LAAKMANN MCDOWELL", status: "Available", issuedTo: null, tags: ["Programming", "Career"] },
  { title: "SYSTEM DESIGN INTERVIEW", author: "ALEX XU", status: "Available", issuedTo: null, tags: ["Programming", "Career"] },
  { title: "ELOQUENT JAVASCRIPT", author: "MARIJN HAVERBEKE", status: "Available", issuedTo: null, tags: ["Programming", "JavaScript"] },
  { title: "YOU DON'T KNOW JS", author: "KYLE SIMPSON", status: "Available", issuedTo: null, tags: ["Programming", "JavaScript"] },
  { title: "LEARNING PYTHON", author: "MARK LUTZ", status: "Available", issuedTo: null, tags: ["Programming", "Python"] },
  { title: "FLUENT PYTHON", author: "LUCIANO RAMALHO", status: "Available", issuedTo: null, tags: ["Programming", "Python"] },
  { title: "THE HOBBIT", author: "J.R.R. TOLKIEN", status: "Available", issuedTo: null, tags: ["Fiction", "Fantasy"] },
  { title: "DUNE", author: "FRANK HERBERT", status: "Available", issuedTo: null, tags: ["Fiction", "Sci-Fi"] },
  { title: "FOUNDATION", author: "ISAAC ASIMOV", status: "Available", issuedTo: null, tags: ["Fiction", "Sci-Fi"] },
  { title: "FAHRENHEIT 451", author: "RAY BRADBURY", status: "Available", issuedTo: null, tags: ["Fiction", "Dystopia"] },
  { title: "THE ROAD", author: "CORMAC MCCARTHY", status: "Available", issuedTo: null, tags: ["Fiction"] },
  { title: "GONE WITH THE WIND", author: "MARGARET MITCHELL", status: "Available", issuedTo: null, tags: ["Fiction", "Classic"] },
  { title: "THE KITE RUNNER", author: "KHALED HOSSEINI", status: "Available", issuedTo: null, tags: ["Fiction"] },
  { title: "A THOUSAND SPLENDID SUNS", author: "KHALED HOSSEINI", status: "Available", issuedTo: null, tags: ["Fiction"] },
  { title: "THE GIRL WITH THE DRAGON TATTOO", author: "STIEG LARSSON", status: "Available", issuedTo: null, tags: ["Fiction", "Thriller"] },
  { title: "GONE GIRL", author: "GILLIAN FLYNN", status: "Available", issuedTo: null, tags: ["Fiction", "Thriller"] }
];

let books = JSON.parse(localStorage.getItem("books")) || [];
let readers = JSON.parse(localStorage.getItem("readers")) || {};

// Seed default books if the library is empty or has old small dataset
if (books.length < 100) {
  books = DEFAULT_BOOKS.map(b => ({ ...b }));
  localStorage.setItem("books", JSON.stringify(books));
}

function saveBooks() {
  localStorage.setItem("books", JSON.stringify(books));
}

function saveReaders() {
  localStorage.setItem("readers", JSON.stringify(readers));
}

// ============= HELPERS =============
function getIssuedCount() {
  return books.filter(b => b.status === "Issued").length;
}

function getAvailableCount() {
  return books.filter(b => b.status === "Available").length;
}

// ============= PAGE SWITCHING (Landing ↔ App) =============
function showApp(startSection) {
  document.getElementById("landingPage").classList.add("hidden");
  document.getElementById("appPage").classList.remove("hidden");
  window.scrollTo(0, 0);
  if (startSection) {
    // delay to let the DOM paint
    setTimeout(() => {
      document.querySelector(`.nav-item[data-section="${startSection}"]`)?.click();
    }, 50);
  }
}

function showLanding() {
  document.getElementById("appPage").classList.add("hidden");
  document.getElementById("landingPage").classList.remove("hidden");
  window.scrollTo(0, 0);
}

function setupLandingNav() {
  // All CTA / hero launch buttons
  const launchers = [
    "launchAppBtn",
    "launchAppBtn2",
    "heroLaunchBtn",
    "ctaLaunchBtn"
  ];
  launchers.forEach(id => {
    const el = document.getElementById(id);
    if (el) el.addEventListener("click", () => showApp("dashboardSection"));
  });

  // Footer app section links
  const footerDashboard = document.getElementById("footerDashboardLink");
  const footerBooks = document.getElementById("footerBooksLink");
  const footerIssued = document.getElementById("footerIssuedLink");

  if (footerDashboard) footerDashboard.addEventListener("click", (e) => { e.preventDefault(); showApp("dashboardSection"); });
  if (footerBooks) footerBooks.addEventListener("click", (e) => { e.preventDefault(); showApp("booksSection"); });
  if (footerIssued) footerIssued.addEventListener("click", (e) => { e.preventDefault(); showApp("issuedSection"); });

  // Back to home from app
  const backBtn = document.getElementById("backToHomeBtn");
  if (backBtn) backBtn.addEventListener("click", showLanding);

  // Hamburger menu
  const hamburger = document.getElementById("hamburger");
  const mobileMenu = document.getElementById("mobileMenu");
  if (hamburger && mobileMenu) {
    hamburger.addEventListener("click", () => {
      mobileMenu.classList.toggle("open");
    });
  }

  // Close mobile menu when clicking links inside it
  if (mobileMenu) {
    mobileMenu.querySelectorAll("a, button").forEach(el => {
      el.addEventListener("click", () => mobileMenu.classList.remove("open"));
    });
  }

  // Navbar scroll shadow
  const navbar = document.getElementById("navbar");
  if (navbar) {
    window.addEventListener("scroll", () => {
      navbar.classList.toggle("scrolled", window.scrollY > 20);
    }, { passive: true });
  }
}

// ============= SCROLL REVEAL =============
function setupScrollReveal() {
  const candidates = document.querySelectorAll(
    ".feature-card, .step-card, .tech-card, .arch-box, .cta-inner, .hero-stat"
  );
  candidates.forEach(el => el.classList.add("reveal"));

  const observer = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
      if (entry.isIntersecting) {
        entry.target.classList.add("visible");
        observer.unobserve(entry.target);
      }
    });
  }, { threshold: 0.12 });

  candidates.forEach(el => observer.observe(el));
}

// ============= STATS & SUMMARY =============
function updateStats() {
  const total = books.length;
  const available = getAvailableCount();
  const issued = getIssuedCount();

  const setById = (id, val) => {
    const el = document.getElementById(id);
    if (el) el.textContent = val;
  };

  setById("totalBooks", total);
  setById("availableBooks", available);
  setById("issuedBooks", issued);

  const totalBadge = document.getElementById("totalBooksBadge");
  if (totalBadge) totalBadge.textContent = `${total} book${total === 1 ? "" : "s"}`;

  setById("summaryTotal", total);
  setById("summaryAvailable", available);
  setById("summaryIssued", issued);

  const booksCountLabel = document.getElementById("booksCountLabel");
  if (booksCountLabel) booksCountLabel.textContent = `${total} book${total === 1 ? "" : "s"}`;

  const collDisplay = document.getElementById("collectionDisplay");
  if (collDisplay) collDisplay.textContent = `${total} BOOK${total === 1 ? "" : "S"}`;
}

// ============= RENDER BOOKS TABLE =============
function displayBooks() {
  const bookList = document.getElementById("bookList");
  const booksEmptyState = document.getElementById("booksEmptyState");
  const searchValue = document.getElementById("search")?.value.trim().toLowerCase() || "";
  const statusFilter = document.getElementById("statusFilter")?.value || "all";

  let filtered = books.filter(book => {
    const personName = book.issuedTo?.name || "";
    const personPhone = book.issuedTo?.phone || "";
    const personAddress = book.issuedTo?.address || "";

    const matchesSearch =
      !searchValue ||
      book.title.toLowerCase().includes(searchValue) ||
      book.author.toLowerCase().includes(searchValue) ||
      personName.toLowerCase().includes(searchValue) ||
      personPhone.toLowerCase().includes(searchValue) ||
      personAddress.toLowerCase().includes(searchValue) ||
      (book.tags || []).some(t => t.toLowerCase().includes(searchValue));

    const matchesStatus =
      statusFilter === "all" ? true : book.status.toLowerCase() === statusFilter;

    return matchesSearch && matchesStatus;
  });

  bookList.innerHTML = "";

  if (!filtered.length) {
    if (booksEmptyState) booksEmptyState.hidden = false;
  } else {
    if (booksEmptyState) booksEmptyState.hidden = true;
  }

  filtered.forEach(book => {
    const realIndex = books.indexOf(book);
    const isIssued = book.status === "Issued";

    const issuedInfo = isIssued && book.issuedTo
      ? `<div class="issued-extra">
           <small>To: ${book.issuedTo.name} (${book.issuedTo.phone})</small><br>
           <small>Address: ${book.issuedTo.address}</small><br>
           <small>Issued: ${book.issuedTo.date} · Return by: ${book.issuedTo.submitDate}</small>
         </div>`
      : "";

    const row = document.createElement("tr");
    row.innerHTML = `
      <td>
        <strong style="cursor:pointer;title:" data-tag-index="${realIndex}">${book.title}</strong>
        <div class="cell-sub tags-line">
          ${(book.tags && book.tags.length)
        ? book.tags.map(t => `<span class="tag-pill">${t}</span>`).join(" ")
        : "<span class='tag-pill tag-pill-empty'>no tags</span>"}
        </div>
      </td>
      <td>${book.author}</td>
      <td>
        <span class="status-pill status-${isIssued ? "issued" : "available"}">
          ${book.status}
        </span>
        ${issuedInfo}
      </td>
      <td>
        <button class="btn-primary btn-small" data-action="toggle" data-index="${realIndex}">
          ${isIssued ? "✓ Return" : "Issue"}
        </button>
        <button
          class="btn-secondary btn-small"
          data-action="edit"
          data-index="${realIndex}"
          ${isIssued ? "disabled" : ""}
        >
          Edit
        </button>
        <button
          class="btn-secondary btn-small btn-danger"
          data-action="delete"
          data-index="${realIndex}"
        >
          Delete
        </button>
      </td>
    `;
    bookList.appendChild(row);
  });

  updateStats();
  loadIssuedBooks();
  attachTagClickHandlers();
}

// ============= ADD / EDIT / DELETE =============
function addBook() {
  const titleInput = document.getElementById("title");
  const authorInput = document.getElementById("author");
  const hint = document.getElementById("addBookHint");

  const title = titleInput.value.trim();
  const author = authorInput.value.trim();

  if (!title || !author) {
    if (hint) {
      hint.textContent = "Please enter both title and author.";
      hint.style.color = "#ef4444";
    }
    return;
  }

  books.push({ title, author, status: "Available", issuedTo: null, tags: [] });
  saveBooks();
  titleInput.value = "";
  authorInput.value = "";
  if (hint) {
    hint.textContent = "✓ Book added successfully.";
    hint.style.color = "#16a34a";
    setTimeout(() => { hint.textContent = ""; }, 3000);
  }
  displayBooks();
}

function editBook(index) {
  const current = books[index];
  openEditModal(index, current);
}

function openEditModal(index, current) {
  // Inline edit using a quick custom prompt-like modal approach using the issue modal fields reuse
  // We use a temporary approach: change the title inline with a simple replacement
  const newTitle = window.prompt("Edit Book Title:", current.title);
  const newAuthor = window.prompt("Edit Author Name:", current.author);

  if (newTitle === null || newAuthor === null) return;

  const t = newTitle.trim();
  const a = newAuthor.trim();

  if (!t || !a) { alert("Title and author cannot be empty."); return; }

  books[index].title = t;
  books[index].author = a;
  saveBooks();
  displayBooks();
}

function deleteBook(index) {
  if (!confirm(`Delete "${books[index].title}"?`)) return;
  books.splice(index, 1);
  saveBooks();
  displayBooks();
}

// ============= PERSON / READER =============
function ensureReader(name, phone, address) {
  if (!readers[phone]) {
    readers[phone] = { name, phone, address, points: 0, totalBooks: 0 };
  } else {
    readers[phone].name = name;
    readers[phone].address = address;
  }
}

function recordIssueForReader(name, phone, address) {
  ensureReader(name, phone, address);
  readers[phone].totalBooks = (readers[phone].totalBooks || 0) + 1;
  readers[phone].points = (readers[phone].points || 0) + 10;
  saveReaders();
}

// ============= ISSUE MODAL =============
let pendingIssueIndex = null;

function openIssueModal(index) {
  pendingIssueIndex = index;
  const modal = document.getElementById("issueModal");
  if (!modal) return;
  const bookNameEl = document.getElementById("issueModalBookName");
  if (bookNameEl) bookNameEl.textContent = `Issuing: "${books[index].title}"`;

  // Clear all fields
  ["issueName", "issuePhone", "issueAddress", "issueReturnDate"].forEach(id => {
    const el = document.getElementById(id);
    if (el) el.value = "";
  });
  const errEl = document.getElementById("issueError");
  if (errEl) errEl.textContent = "";

  modal.style.display = "flex";  // show modal
  document.body.style.overflow = "hidden"; // prevent background scroll
  setTimeout(() => document.getElementById("issueName")?.focus(), 50);
}

function closeIssueModal() {
  const modal = document.getElementById("issueModal");
  if (modal) modal.style.display = "none";
  document.body.style.overflow = "";
  pendingIssueIndex = null;
}

function confirmIssue() {
  const name = document.getElementById("issueName")?.value.trim();
  const phone = document.getElementById("issuePhone")?.value.trim();
  const address = document.getElementById("issueAddress")?.value.trim();
  const returnDate = document.getElementById("issueReturnDate")?.value.trim();
  const errorEl = document.getElementById("issueError");

  if (!name || !phone || !address || !returnDate) {
    if (errorEl) errorEl.textContent = "All fields are required.";
    return;
  }

  if (pendingIssueIndex === null) return;

  const today = new Date();
  const dateString = today.toLocaleDateString(undefined, {
    year: "numeric", month: "short", day: "numeric"
  });

  books[pendingIssueIndex].status = "Issued";
  books[pendingIssueIndex].issuedTo = {
    name, phone, address,
    date: dateString,
    submitDate: returnDate
  };

  recordIssueForReader(name, phone, address);
  saveBooks();
  closeIssueModal();
  displayBooks();
}

function setupIssueModal() {
  document.getElementById("issueModalClose")?.addEventListener("click", closeIssueModal);
  document.getElementById("issueModalCancel")?.addEventListener("click", closeIssueModal);
  document.getElementById("issueModalConfirm")?.addEventListener("click", confirmIssue);

  // Close on overlay click
  document.getElementById("issueModal")?.addEventListener("click", (e) => {
    if (e.target === e.currentTarget) closeIssueModal();
  });

  // Close on Escape key
  document.addEventListener("keydown", (e) => {
    if (e.key === "Escape") closeIssueModal();
  });

  // Confirm on Enter in last field
  document.getElementById("issueReturnDate")?.addEventListener("keydown", (e) => {
    if (e.key === "Enter") confirmIssue();
  });
}

// ============= RETURN FLOW =============
function returnBookFlow(index) {
  const book = books[index];
  if (!confirm(`Mark "${book.title}" as returned?`)) return;

  const phone = book.issuedTo?.phone;
  if (phone && readers[phone]) {
    readers[phone].points = (readers[phone].points || 0) + 2;
    saveReaders();
  }

  books[index].status = "Available";
  books[index].issuedTo = null;
  saveBooks();
  displayBooks();
}

function handleToggleStatus(index) {
  const book = books[index];
  if (book.status === "Available") {
    openIssueModal(index);
  } else {
    returnBookFlow(index);
  }
}

// ============= ISSUED LIST PAGE =============
function loadIssuedBooks() {
  const issuedList = document.getElementById("issuedList");
  const issuedEmptyState = document.getElementById("issuedEmptyState");
  if (!issuedList) return;

  issuedList.innerHTML = "";

  const issuedBooks = books.filter(book => book.status === "Issued");

  if (!issuedBooks.length) {
    if (issuedEmptyState) issuedEmptyState.hidden = false;
    return;
  }
  if (issuedEmptyState) issuedEmptyState.hidden = true;

  issuedBooks.forEach(book => {
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td><strong>${book.title}</strong><div class="cell-sub">${book.author}</div></td>
      <td>${book.issuedTo?.name || "—"}</td>
      <td>${book.issuedTo?.phone || "—"}</td>
      <td>${book.issuedTo?.date || "—"}</td>
      <td>${book.issuedTo?.submitDate || "—"}</td>
    `;
    issuedList.appendChild(tr);
  });
}

// ============= TAGS =============
function attachTagClickHandlers() {
  const titleEls = document.querySelectorAll("#bookList tr td:first-child strong");
  titleEls.forEach(el => {
    el.style.cursor = "pointer";
    el.title = "Click to add a tag";
    el.addEventListener("click", () => {
      const idx = Number(el.getAttribute("data-tag-index"));
      const book = books[idx];
      const input = prompt(`Add tag for "${book.title}" (e.g. Fiction, CS, Novel):`);
      if (input === null) return;
      const tag = input.trim();
      if (!tag) return;
      book.tags = book.tags || [];
      if (!book.tags.includes(tag)) {
        book.tags.push(tag);
        saveBooks();
        displayBooks();
      } else {
        alert("Tag already exists for this book.");
      }
    });
  });
}

// ============= SECTION NAVIGATION =============
function showSectionById(id) {
  document.querySelectorAll(".section").forEach(sec => sec.classList.remove("visible"));
  const target = document.getElementById(id);
  if (target) target.classList.add("visible");
}

function setupNav() {
  const navItems = document.querySelectorAll(".nav-item");
  navItems.forEach(item => {
    item.addEventListener("click", () => {
      const sectionId = item.getAttribute("data-section");
      navItems.forEach(i => i.classList.remove("active"));
      item.classList.add("active");
      showSectionById(sectionId);
      if (sectionId === "issuedSection") loadIssuedBooks();
    });
  });

  const quickAdd = document.getElementById("quickAddBookBtn");
  if (quickAdd) {
    quickAdd.addEventListener("click", () => {
      showApp("booksSection");
      setTimeout(() => document.getElementById("title")?.focus(), 100);
    });
  }

  const viewIssuedBtn = document.getElementById("viewIssuedBtn");
  if (viewIssuedBtn) {
    viewIssuedBtn.addEventListener("click", () => showApp("issuedSection"));
  }
}

// ============= BOOKS INTERACTIONS =============
function setupBooksInteractions() {
  document.getElementById("addBookBtn")?.addEventListener("click", addBook);

  document.getElementById("search")?.addEventListener("input", displayBooks);
  document.getElementById("statusFilter")?.addEventListener("change", displayBooks);

  // Enter key to add book
  ["title", "author"].forEach(id => {
    document.getElementById(id)?.addEventListener("keydown", e => {
      if (e.key === "Enter") addBook();
    });
  });

  const bookList = document.getElementById("bookList");
  if (bookList) {
    bookList.addEventListener("click", (e) => {
      const btn = e.target.closest("button");
      if (!btn) return;

      const action = btn.getAttribute("data-action");
      const index = Number(btn.getAttribute("data-index"));
      if (Number.isNaN(index)) return;

      if (action === "toggle") {
        handleToggleStatus(index);
      } else if (action === "edit") {
        if (!btn.disabled) editBook(index);
      } else if (action === "delete") {
        deleteBook(index);
      }
    });
  }
}

// ============= DARK MODE =============
function applyThemeFromStorage() {
  if (localStorage.getItem("theme") === "dark") {
    document.body.classList.add("dark");
  }
}

function toggleTheme() {
  document.body.classList.toggle("dark");
  const isDark = document.body.classList.contains("dark");
  localStorage.setItem("theme", isDark ? "dark" : "light");
  updateThemeToggleLabel();
}

function updateThemeToggleLabel() {
  const btn = document.getElementById("themeToggle");
  if (!btn) return;
  const isDark = document.body.classList.contains("dark");
  btn.textContent = isDark ? "☀️ Light mode" : "🌙 Dark mode";
}

function setupThemeToggle() {
  document.getElementById("themeToggle")?.addEventListener("click", toggleTheme);
  updateThemeToggleLabel();
}

// ============= INIT =============
document.addEventListener("DOMContentLoaded", () => {
  applyThemeFromStorage();
  setupLandingNav();
  setupScrollReveal();
  setupNav();
  setupBooksInteractions();
  setupIssueModal();
  setupThemeToggle();
  displayBooks();
  showSectionById("dashboardSection");
});
