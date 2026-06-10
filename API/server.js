require('dotenv').config();
const express = require('express');
const mongoose = require('mongoose');
const app = express();
const port = process.env.PORT;
const uri = process.env.MONGO_URI;

// Middleware per parsejar el cos de les sol·licituds a JSON
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

console.log("starting server");
console.log("URI: ", uri, port);
const clientOptions = { family: 4, serverApi: { version: '1', strict: true, deprecationErrors: true }};

if (uri != "mongodb://????") {
  mongoose.connect(uri, clientOptions)
    .then(() => console.log('Connected to MongoDB: albums'))
    .catch(err => console.log('Error connecting to MongoDB:', err));
}
// Definició del model de dades (un exemple simple d'un model de "Usuari")
const albumsSchema = new mongoose.Schema({
  title: { type: String, required: true },
  artist: { type: String, required: true },
  date: { type: String, required: true }
},{ versionKey: false });

const Albums = mongoose.model('albums', albumsSchema, 'albums');


/******************************************************** */
/******************************************************** */
/******************************************************** */
/******************************************************** */
/******************************************************** */
/**
 * END POINTS
 */
//  '/' (GET) 
// per comprovar que el servidor està funcionant
// respondre amb json {"message": "Yout API is running!"}
// També console.log("Yout API is running - ARA!") al servidor quan es rebi una petició a aquesta ruta
/****************************/
/** Ex 6a ESCRIU EL END POINT */
/****************************/
app.get('/', (req, res) => {
  res.send("Your API is running!");
  console.log("Your API is running");
});

app.get('/list', async (req, res) => {
  try {
    const albums = await Albums.find();
    res.status(200).json(albums);
  } catch (err) {
    res.status(500).json({ message: 'Error en el filtre de dates', error: err.message });
  }
});

// '/albums/:dataini/:datafi' (GET)
// Ruta per filtrar els àlbums per data
// Respon amb code 200 i un json amb els àlbums que tinguin una data entre dataini i datafi (ambdós inclosos)
/****************************/
/** Ex 6b ESCRIU EL END POINT */
/****************************/
app.get('/list/:dataini/:datafi', async (req, res) => {
  try {
    const { dataini, datafi } = req.params;
    const albums = await Albums.find({
      date: {
        $gte: dataini,
        $lte: datafi
      }
    });
    res.status(200).json(albums);
  } catch (err) {
    res.status(500).json({ message: 'Error en el filtre de dates', error: err.message });
  }
});

// '/add' (POST)
// Ruta per afegir un album
// Rebre al body un json amb les dades de l'àlbum a afegir (title, artist, date)
// Respon amb code 201 i un json amb el missatge "Album added successfully" si s'ha afegit correctament
// Si hi ha un error, respon amb code 400 i un json amb el missatge "Error adding album" i l'error detallat
/****************************/
/** Ex 6c ESCRIU EL END POINT */
/****************************/
app.post('/add/', async (req, res) => {
  try {
    const nouAlbum = new Albums(req.body);
    const guardat = await nouAlbum.save();
    res.status(201).json({ message: 'Album added succesfully' });
  } catch (err) {
    res.status(400).json({ message: 'Error adding album', error: err.mesage });
  }
})

app.put('/update', async (req, res) => {
  try {
    const {_id, dades} = req.body;
    const actualitzat = await Albums.findByIdAndUpdate(_id, dades, {new: true})
    if (!actualitzat) return res.status(404).json({message: 'Album no trobat'});
    res.status(200).json(actualitzat);
  } catch (err) {
    res.status(400).json({message: 'Error al actualizar', error: err.message});
  }
})

app.delete('/delete', async (req, res) => {
  try {
    const {_id} = req.body;
    const eliminat = await Albums.findByIdAndDelete(_id);
    if (!eliminat) return res.status(404).json({message: 'Album no trobat'});
    res.status(200).json({message: 'Album eliminat correctament'});
  } catch (err) {
    res.status(400).json({message: 'Error al eliminar', error: err.message});
  }
})

// Inicia el servidor
if (uri != "mongodb://????") {
  app.listen(port,  '0.0.0.0', () => {
    console.log(`Server is running on http://localhost:${port}`);
  });
}