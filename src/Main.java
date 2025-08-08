const text = inputText3;

// Hilfsfunktion zur Extraktion per Regex
function extract(pattern) {
    const match = text.match(pattern);
    return match ? match[1].trim() : null;
}
// ----------------------
// Name (Herr/Frau entfernen)
const fullNameRaw = extract(/Ansprechpartner[\s\S]*?(?:Herr|Frau)?\s+([A-Za-zÀ-ÿ\-'\s]+)/i);
let fullNameCleaned = fullNameRaw;
if (fullNameRaw?.startsWith("Herr ") || fullNameRaw?.startsWith("Frau ")) {
fullNameCleaned = fullNameRaw.slice(5).trim();
}
        const parts = fullNameCleaned.split(/\s+/);
firstName = parts.slice(0, -1).join(" ");
lastName = parts.slice(-1).join(" ");

// ----------------------
// Telefon (0041 → 0)
let phoneRaw = extract(/Telefon[\s\S]*?(\d{10,})/i);
let phone = phoneRaw ? phoneRaw.replace(/^0041/, '0') : null;

// ----------------------
// E-Mail
        const email = extract(/E-Mail[\s\S]*?([a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,})/i);

// ----------------------
// Adresse: Straße, PLZ, Stadt
let street = null;
let houseNumber = null;
let zip = null;
let city = null;

const lines = text.split('\n');
const anschriftIndex = lines.findIndex(line => line.trim().startsWith('*Anschrift*'));

let streetLine = null;
let zipCityLine = null;
let foundLines = 0;

if (anschriftIndex !== -1) {
        for (let i = anschriftIndex + 1; i < lines.length && foundLines < 2; i++) {
        const line = lines[i].trim();
        if (line !== '') {
        if (foundLines === 0) streetLine = line;
            if (foundLines === 1) zipCityLine = line;
foundLines++;
        }
        }
        }

        if (streetLine) {
        const streetParts = streetLine.match(/^(.+?)\s+(\d+[a-zA-Z]*)$/);
        if (streetParts) {
street = streetParts[1];
houseNumber = streetParts[2];
        }
        }

        if (zipCityLine) {
        const zipCityParts = zipCityLine.match(/^(\d{4})\s+(.*)$/);
        if (zipCityParts) {
zip = zipCityParts[1];
city = zipCityParts[2];
        }
        }

// ----------------------
// Dachform
        const roofType = extract(/Dachform.*?\*\n*([^\n\r]+)/i);

// Hausart
        const houseType = extract(/Photovoltaik installieren.*?\*\n*([^\n\r]+)/i);

// ----------------------
// Ergebnis
        console.log({
    firstName,
            lastName,
            phone,
            email,
            street,
            houseNumber,
            zip,
            city,
            roofType,
            houseType
});