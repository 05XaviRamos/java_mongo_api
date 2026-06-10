package com.dam.uf3.mongo_api;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        View view = new View();
        Model model = new Model();
        Scanner sc = new Scanner(System.in);
        int option = -1;
        while (option != 0) {
            option = view.mostrarMenu();
            switch (option) {
                case 1:
                    System.out.print("Escriu el titol de l'album: ");
                    String title = sc.nextLine();
                    System.out.print("Escriu el nom de l'artista: ");
                    String artist = sc.nextLine();
                    System.out.print("Esctiu la data en format aaaa/mm/dd: ");
                    String date = sc.nextLine();
                    Album newAlbum = new Album(title, artist, date);
                    model.inserirAlbum(newAlbum);
                    break;
                case 2:
                    view.mostrarAlbums(model.getAllAlbums());
                    System.out.print("Escriu el id del album a eliminar: ");
                    String id = sc.nextLine();
                    model.deleteAlbum(id);
                    break;
                case 3:
                    view.mostrarAlbums(model.getAllAlbums());
                    System.out.print("Escriu el id del album a eliminar: ");
                    String albumid = sc.nextLine();
                    System.out.print("Escriu el titol de l'album: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Escriu el nom de l'artista: ");
                    String newArtist = sc.nextLine();
                    System.out.print("Esctiu la data en format aaaa/mm/dd: ");
                    String newDate = sc.nextLine();
                    Album editedAlbum = new Album(newTitle, newArtist, newDate);
                    model.updateAlbum(albumid, editedAlbum);
                    break;
                case 4:
                    view.mostrarAlbums(model.getAllAlbums());
                    break;
                case 5:
                    System.out.print("Escriu la data d'inici: ");
                    String inici = sc.nextLine();
                    System.out.print("Escriu la data de fi: ");
                    String fi = sc.nextLine();
                    view.mostrarAlbums(model.getAlbumByDate(inici, fi));
                    break;
                case 6:
                    System.out.print("Escriu el titol de l'album: ");
                    String filtreAlbum = sc.nextLine();
                    view.mostrarAlbums(model.getFilteredAlbum(filtreAlbum));
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Valor incorrecte");
                    break;
            }
        }
    }
}
