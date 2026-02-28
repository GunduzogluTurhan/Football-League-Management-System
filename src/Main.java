import javax.tools.ForwardingFileObject;

public class Main {
    public static void main(String[] args) {


        Team Arsenal = new Team("Arsenal", 1886, 0, 0);
        Team Galatasaray = new Team("Galatasaray", 1905, 0, 0);
        Team Atletico = new Team("Atletico Madrid", 1734, 0, 0);
        Team City = new Team("Manchester City", 1880, 0, 0);
        Team Real = new Team("Real Madrid", 1902, 0, 0);
        Team Barca = new Team("Barcelona", 1899, 0, 0);
        Team Fenerbahce = new Team("Fenerbahce", 1907, 0, 0);
        Team Chelsea = new Team("Chelsea", 1874, 0, 0);
        Team Liverpool = new Team("Liverpool", 1887, 0, 0);
        Team United = new Team("Manchester United", 1906, 0, 0);
        Team Tottenham = new Team("Tottenham", 1912, 0, 0);
        Team Besiktas = new Team("Besiktas", 1903, 0, 0);
        Team Sevilla = new Team("Sevilla", 1893, 0, 0);
        Team Benfica = new Team("Benfica", 1932, 0, 0);
        Team Milan = new Team("Milan", 1769, 0, 0);
        Team Inter = new Team("Inter", 1943, 0, 0);
        Team Napoli = new Team("Napoli", 1934, 0, 0);
        Team PSG = new Team("Paris Saint Germain", 1879, 0, 0);



        Team[] teams = {Arsenal, Galatasaray, Atletico, City, Real, Barca, Fenerbahce, Chelsea,
                Liverpool, United, Tottenham, Besiktas, Sevilla, Benfica,
                Milan, Inter, Napoli, PSG};


        QueueMatch queueMatch = new QueueMatch(155);
        queueMatch.scheduleAllMatches(teams);

        StackMatch stackMatch = new StackMatch(155);
        while (!queueMatch.isEmpty()) {

            Match match = queueMatch.peek();
            match.matchSimulation();
            System.out.println(match.team1.getTeamName() + " " + match.scoreTeam1 + " " + match.scoreTeam2 + " " + match.team2.getTeamName());
            match = queueMatch.dequeue();
            stackMatch.push(match);
        }




        LeagueRanking leagueRanking = new LeagueRanking(teams);
        leagueRanking.displayRankings();


        Player icardi = new Player(" Icardi", 1, "Forward");
        Player muslera = new Player("Muslera", 2, "Goalkeeper");
        Player osimhen = new Player("Osimhen", 3, "Forward");
        Player sara = new Player("Gabriel Sara", 4, "Midfield");
        Player mertens = new Player("Mertens", 5, "Forward");
        Player davinson = new Player("Davinson Sanchez", 6, "Defence");
        Player abdulkerim = new Player("Abdülkerim Bardakçı", 7, "Defence");
        Player jacobs = new Player("Jacobs", 8, "Defence");
        Player jelert = new Player("Elias Jelert", 9, "Defence");
        Player torreira = new Player("Torreira", 10, "Midfield");
        Player akgun = new Player("Yunus", 11, "Forward");
        Player yılmaz = new Player("Barış Alper Yılmaz", 12, "Forward");


        Galatasaray.addPlayerToTeam(muslera);
        Galatasaray.addPlayerToTeam(abdulkerim);
        Galatasaray.addPlayerToTeam(davinson);
        Galatasaray.addPlayerToTeam(jacobs);
        Galatasaray.addPlayerToTeam(jelert);
        Galatasaray.addPlayerToTeam(torreira);
        Galatasaray.addPlayerToTeam(sara);
        Galatasaray.addPlayerToTeam(yılmaz);
        Galatasaray.addPlayerToTeam(akgun);
        Galatasaray.addPlayerToTeam(mertens);
        Galatasaray.addPlayerToTeam(icardi);
        Galatasaray.addPlayerToTeam(osimhen);

        Galatasaray.playerList.searchPlayer(2);
        Galatasaray.playerList.searchPlayer(6);
        Galatasaray.playerList.searchPlayer(7);

        Galatasaray.deletePlayerFromTeam(2);
        Galatasaray.deletePlayerFromTeam(6);
        Galatasaray.deletePlayerFromTeam(7);

        Galatasaray.playerList.getRandomPlayer();
        Sevilla.playerList.getRandomPlayer();




        Player oblak = new Player("Oblak", 13, "Goalkeeper");
        Player gimenez = new Player("Gimenez", 14, "Defence");
        Player lenglet = new Player("Lenglet", 15, "Defence");
        Player azpilicueta = new Player("Azpilicueta", 16, "Defence");
        Player witsel = new Player("Witsel", 17, "Defence");
        Player koke = new Player("Koke", 18, "Midfield");
        Player riquelme = new Player("Riquelme", 19, "Midfield");
        Player griezmann = new Player("Griezmann", 20, "Forward");
        Player alvarez = new Player("Alvarez", 21, "Forward");

        Atletico.addPlayerToTeam(oblak);
        Atletico.addPlayerToTeam(gimenez);
        Atletico.addPlayerToTeam(lenglet);
        Atletico.addPlayerToTeam(azpilicueta);
        Atletico.addPlayerToTeam(witsel);
        Atletico.addPlayerToTeam(koke);
        Atletico.addPlayerToTeam(riquelme);
        Atletico.addPlayerToTeam(griezmann);
        Atletico.addPlayerToTeam(alvarez);


        Player raya = new Player("Raya", 22, "Goalkeeper");
        Player saliba = new Player("W.Saliba", 23, "Defence");
        Player jorginho = new Player("Jorginho", 24, "Midfield");
        Player rice = new Player("D.Rice", 25, "Midfield");
        Player saka = new Player("B.Saka", 26, "Forward");
        Player trossard = new Player("L.Trossard", 27, "Forward");

        Arsenal.addPlayerToTeam(raya);
        Arsenal.addPlayerToTeam(saliba);
        Arsenal.addPlayerToTeam(jorginho);
        Arsenal.addPlayerToTeam(rice);
        Arsenal.addPlayerToTeam(saka);
        Arsenal.addPlayerToTeam(trossard);


        Player ederson = new Player("Ederson", 28, "Goalkeeper");
        Player gvardiol = new Player("Gvardiol", 29, "Defence");
        Player dias = new Player("Dias", 30, "Defence");
        Player silva = new Player("Bernardo Silva", 31, "Midfield");
        Player deBruyne = new Player("De Bruyne", 32, "Midfield");
        Player rodri = new Player("Rodri", 33, "Midfield");
        Player haaland = new Player("Haaland", 34, "Forward");

        City.addPlayerToTeam(ederson);
        City.addPlayerToTeam(gvardiol);
        City.addPlayerToTeam(dias);
        City.addPlayerToTeam(silva);
        City.addPlayerToTeam(deBruyne);
        City.addPlayerToTeam(rodri);
        City.addPlayerToTeam(haaland);

        Player courtois = new Player("Courtois", 35, "Goalkeeper");
        Player carvajal = new Player("Carvajal", 36, "Defence");
        Player alaba = new Player("Alaba", 37, "Defence");
        Player modric = new Player("Modric", 38, "Midfield");
        Player kroos = new Player("Kroos", 39, "Midfield");
        Player arda = new Player("Arda", 40, "Midfield");
        Player mbappe = new Player("Mbappe", 41, "Forward");

        Real.addPlayerToTeam(courtois);
        Real.addPlayerToTeam(carvajal);
        Real.addPlayerToTeam(alaba);
        Real.addPlayerToTeam(modric);
        Real.addPlayerToTeam(kroos);
        Real.addPlayerToTeam(arda);
        Real.addPlayerToTeam(mbappe);

        Player terStegen = new Player("Ter Stegen", 42, "Goalkeeper");
        Player kounde = new Player("Kounde", 43, "Defence");
        Player garcia = new Player("Garcia", 44, "Defence");
        Player deJong = new Player("De Jong", 45, "Midfield");
        Player olmo = new Player("Olmo", 46, "Midfield");
        Player raphinha = new Player("Raphinha", 47, "Forward");
        Player lewandowski = new Player("Lewandowski", 48, "Forward");
        Player yamal = new Player("Lamine Yamal", 49, "Forward");

        Barca.addPlayerToTeam(terStegen);
        Barca.addPlayerToTeam(kounde);
        Barca.addPlayerToTeam(garcia);
        Barca.addPlayerToTeam(deJong);
        Barca.addPlayerToTeam(olmo);
        Barca.addPlayerToTeam(raphinha);
        Barca.addPlayerToTeam(lewandowski);
        Barca.addPlayerToTeam(yamal);


        Player livakovic = new Player("Livakovic", 50, "Goalkeeper");
        Player djiku = new Player("Djiku", 51, "Defence");
        Player caglar = new Player("Çağlar", 52, "Defence");
        Player fred = new Player("Fred", 53, "Midfield");
        Player ismail = new Player("İsmail Yüksek", 54, "Midfield");
        Player szymanski = new Player("Szymanski", 55, "Forward");
        Player tadic = new Player("D.Tadic", 56, "Forward");
        Player dzeko = new Player("E.Dzeko", 57, "Forward");

        Fenerbahce.addPlayerToTeam(livakovic);
        Fenerbahce.addPlayerToTeam(djiku);
        Fenerbahce.addPlayerToTeam(caglar);
        Fenerbahce.addPlayerToTeam(fred);
        Fenerbahce.addPlayerToTeam(ismail);
        Fenerbahce.addPlayerToTeam(szymanski);
        Fenerbahce.addPlayerToTeam(tadic);
        Fenerbahce.addPlayerToTeam(dzeko);

        Player kepa = new Player("Kepa", 58, "Goalkeeper");
        Player cucurella = new Player("Cucurella", 59, "Defence");
        Player james = new Player("James", 60, "Defence");
        Player enzo = new Player("E.fernandez", 61, "Midfield");
        Player palmer = new Player("C.Palmer", 62, "Midfield");
        Player felix = new Player("J.Felix", 63, "Forward");

        Chelsea.addPlayerToTeam(kepa);
        Chelsea.addPlayerToTeam(cucurella);
        Chelsea.addPlayerToTeam(james);
        Chelsea.addPlayerToTeam(enzo);
        Chelsea.addPlayerToTeam(palmer);
        Chelsea.addPlayerToTeam(felix);

        Player becker = new Player("A.Becker", 64, "Goalkeeper");
        Player vanDijk = new Player("Virgil van dijk", 65, "Defence");
        Player arnold = new Player("Trend Alexander Arnold", 66, "Defence");
        Player elliot = new Player("Elliot", 67, "Midfield");
        Player allister = new Player("Mac Allister", 68, "Midfield");
        Player salah = new Player("M.Salah", 69, "Forward");
        Player diaz = new Player("L.Diaz", 70, "Forward");
        Player nunez = new Player("Nunez", 71, "Forward");
        Player jota = new Player("Jota", 72, "Forward");

        Liverpool.addPlayerToTeam(becker);
        Liverpool.addPlayerToTeam(vanDijk);
        Liverpool.addPlayerToTeam(arnold);
        Liverpool.addPlayerToTeam(elliot);
        Liverpool.addPlayerToTeam(allister);
        Liverpool.addPlayerToTeam(salah);
        Liverpool.addPlayerToTeam(diaz);
        Liverpool.addPlayerToTeam(nunez);
        Liverpool.addPlayerToTeam(jota);

        Player onana = new Player("Onana", 73, "Goalkeeper");
        Player dalot = new Player("Dalot", 74, "Defence");
        Player lindelof = new Player("Lindelof", 75, "Defence");
        Player casemiro = new Player("Casemiro", 76, "Midfield");
        Player fernandes = new Player("B.Fernandes", 77, "Midfield");
        Player rashford = new Player("Rashford", 78, "Forward");
        Player hojlund = new Player("Hojlund", 79, "Forward");
        Player garnacho = new Player("Garnacho", 80, "Forward");

        United.addPlayerToTeam(onana);
        United.addPlayerToTeam(dalot);
        United.addPlayerToTeam(lindelof);
        United.addPlayerToTeam(casemiro);
        United.addPlayerToTeam(fernandes);
        United.addPlayerToTeam(rashford);
        United.addPlayerToTeam(hojlund);
        United.addPlayerToTeam(garnacho);

        Player forster = new Player("Forster", 81, "Goalkeeper");
        Player porro = new Player("Porro", 82, "Defence");
        Player davies = new Player("Davies", 83, "Defence");
        Player kulusevski = new Player("Kulusevski", 84, "Midfield");
        Player maddison = new Player("Maddison", 85, "Midfield");
        Player son = new Player("H.Son", 86, "Forward");
        Player werner = new Player("Werner", 87, "Forward");

        Tottenham.addPlayerToTeam(forster);
        Tottenham.addPlayerToTeam(porro);
        Tottenham.addPlayerToTeam(davies);
        Tottenham.addPlayerToTeam(kulusevski);
        Tottenham.addPlayerToTeam(maddison);
        Tottenham.addPlayerToTeam(son);
        Tottenham.addPlayerToTeam(werner);

        Player mert = new Player("Mert", 88, "Goalkeeper");
        Player paulista = new Player("Paulista", 89, "Defence");
        Player svensson = new Player("Svensson", 90, "Defence");
        Player gedson = new Player("G.Fernandes", 91, "Midfield");
        Player rSilva = new Player("R.Silva", 92, "Forward");
        Player immobile = new Player("Immobile", 93, "Forward");

        Besiktas.addPlayerToTeam(mert);
        Besiktas.addPlayerToTeam(paulista);
        Besiktas.addPlayerToTeam(svensson);
        Besiktas.addPlayerToTeam(gedson);
        Besiktas.addPlayerToTeam(rSilva);
        Besiktas.addPlayerToTeam(immobile);

        Player romero = new Player("Romero", 94, "Goalkeeper");
        Player marcao = new Player("Marcao", 95, "Defence");
        Player saul = new Player("Saul", 96, "Midfield");
        Player bueno = new Player("Bueno ", 97, "Midfield");
        Player isaac = new Player("Isaac", 98, "Forward");
        Player peque = new Player("Peque", 99, "Forward");

        Sevilla.addPlayerToTeam(romero);
        Sevilla.addPlayerToTeam(marcao);
        Sevilla.addPlayerToTeam(saul);
        Sevilla.addPlayerToTeam(bueno);
        Sevilla.addPlayerToTeam(isaac);
        Sevilla.addPlayerToTeam(peque);


        Player trubin = new Player("Trubin", 100, "Goalkeeper");
        Player otamendi = new Player("Otamendi", 101, "Defence");
        Player araujo = new Player("Araujo", 102, "Defence");
        Player diMaria = new Player("Di Maria", 103, "Midfield");
        Player orkun = new Player("Orkun Kökcü", 104, "Midfield");
        Player kerem = new Player("Kerem Akturkoglu", 105, "Forward");

        Benfica.addPlayerToTeam(trubin);
        Benfica.addPlayerToTeam(otamendi);
        Benfica.addPlayerToTeam(araujo);
        Benfica.addPlayerToTeam(diMaria);
        Benfica.addPlayerToTeam(orkun);
        Benfica.addPlayerToTeam(kerem);


        Player maignan = new Player("Maignan", 106, "Goalkeeper");
        Player hernandez = new Player("T.Hernandez", 107, "Defence");
        Player emerson = new Player("Emerson", 108, "Defence");
        Player fofana = new Player("Fofana", 109, "Midfield");
        Player pulisic = new Player("Pulisic", 110, "Midfield");
        Player leao = new Player("R.Leao", 111, "Forward");
        Player morata = new Player("A.Morata", 112, "Forward");

        Milan.addPlayerToTeam(maignan);
        Milan.addPlayerToTeam(hernandez);
        Milan.addPlayerToTeam(emerson);
        Milan.addPlayerToTeam(fofana);
        Milan.addPlayerToTeam(pulisic);
        Milan.addPlayerToTeam(leao);
        Milan.addPlayerToTeam(morata);


        Player sommer = new Player("Sommer", 113, "Goalkeeper");
        Player dimarco = new Player("Dimarco", 114, "Defence");
        Player dumfries = new Player("Dumfries", 115, "Defence");
        Player bastoni = new Player("Bastoni", 116, "Defence");
        Player barella = new Player("Barella", 117, "Midfield");
        Player hakan = new Player("Hakan Calhanoglu", 118, "Midfield");
        Player zielinski = new Player("Zielinski", 119, "Midfield");
        Player thuram = new Player("Thuram", 120, "Forward");

        Inter.addPlayerToTeam(sommer);
        Inter.addPlayerToTeam(dimarco);
        Inter.addPlayerToTeam(dumfries);
        Inter.addPlayerToTeam(bastoni);
        Inter.addPlayerToTeam(barella);
        Inter.addPlayerToTeam(hakan);
        Inter.addPlayerToTeam(zielinski);
        Inter.addPlayerToTeam(thuram);


        Player caprile = new Player("Caprile", 121, "Goalkeeper");
        Player diLorenzo = new Player("Di Lorenzo", 122, "Defence");
        Player spinazzola = new Player("Spinazzola", 123, "Defence");
        Player lobotka = new Player("Lobotka", 124, "Midfield");
        Player neres = new Player("D.Neres", 125, "Forward");
        Player kvara = new Player("Kvaratskhelia", 126, "Forward");
        Player lukaku = new Player("Lukaku", 127, "Forward");

        Napoli.addPlayerToTeam(caprile);
        Napoli.addPlayerToTeam(diLorenzo);
        Napoli.addPlayerToTeam(spinazzola);
        Napoli.addPlayerToTeam(lobotka);
        Napoli.addPlayerToTeam(neres);
        Napoli.addPlayerToTeam(kvara);
        Napoli.addPlayerToTeam(lukaku);

        Player donnarumma = new Player("Donnarumma", 128, "Goalkeeper");
        Player marquinhos = new Player("Marquinhos", 129, "Defence");
        Player hakimi = new Player("A.Hakimi", 130, "Defence");
        Player skriniar = new Player("Skriniar", 131, "Defence");
        Player neves = new Player("Neves", 132, "Midfield");
        Player vitinha = new Player("Vitinha", 133, "Midfield");
        Player asensio = new Player("Asensio", 134, "Forward");
        Player muani = new Player("Kolo Muani", 135, "Forward");

        PSG.addPlayerToTeam(donnarumma);
        PSG.addPlayerToTeam(marquinhos);
        PSG.addPlayerToTeam(hakimi);
        PSG.addPlayerToTeam(skriniar);
        PSG.addPlayerToTeam(neves);
        PSG.addPlayerToTeam(vitinha);
        PSG.addPlayerToTeam(asensio);
        PSG.addPlayerToTeam(muani);


        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Arsenal.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Galatasaray.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        Atletico.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        City.scoreGoal();
        Real.scoreGoal();
        Real.scoreGoal();
        Real.scoreGoal();
        Real.scoreGoal();
        Real.scoreGoal();
        Real.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Barca.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Fenerbahce.scoreGoal();
        Chelsea.scoreGoal();
        Chelsea.scoreGoal();
        Chelsea.scoreGoal();
        Chelsea.scoreGoal();
        Chelsea.scoreGoal();
        Chelsea.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        Liverpool.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        United.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Tottenham.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Besiktas.scoreGoal();
        Sevilla.scoreGoal();
        Sevilla.scoreGoal();
        Sevilla.scoreGoal();
        Sevilla.scoreGoal();
        Sevilla.scoreGoal();
        Sevilla.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Benfica.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Milan.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Inter.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        Napoli.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();
        PSG.scoreGoal();



        // DISPLAY TEAM INFORMATION
        Arsenal.displayTeamInfo();
        Galatasaray.displayTeamInfo();
        City.displayTeamInfo();
        Real.displayTeamInfo();
        Atletico.displayTeamInfo();
        Inter.displayTeamInfo();


        //  INSERT PLAYER BY USING BST
        BinarySearchTreePlayer bstplayer = new BinarySearchTreePlayer();


        bstplayer.insertPlayerBST(icardi);
        bstplayer.insertPlayerBST(arda);
        bstplayer.insertPlayerBST(salah);
        bstplayer.insertPlayerBST(donnarumma);


        // SEARCH FOR PLAYER IN BST
        bstplayer.displaySearchBSTforPlayer(1); // icardi inserted
        bstplayer.displaySearchBSTforPlayer(40); // arda inserted
        bstplayer.displaySearchBSTforPlayer(69); // salah inserted
        bstplayer.displaySearchBSTforPlayer(17); // witsel not inserted


        // INSERT TEAM BY USING BST
        BinarySearchTreeTeam bstTeam = new BinarySearchTreeTeam();

        bstTeam.insertTeamBST(Arsenal);
        bstTeam.insertTeamBST(Barca);
        bstTeam.insertTeamBST(City);
        bstTeam.insertTeamBST(Real);

        // SEARCH FOR TEAM IN BST
        bstTeam.displaySearchBSTforTeam(1899); // Barca inserted
        bstTeam.displaySearchBSTforTeam(1886); // Arsenal inserted
        bstTeam.displaySearchBSTforTeam(1902); // Real inserted
        bstTeam.displaySearchBSTforTeam(1907); // Fenerbahce not inserted


        // Updating Team and Player
        System.out.println("Before update :");
        Arsenal.displayTeamInfo();
        Arsenal.updatePlayerInTeam("Update L.Trossard", 27, "Forward", 5);
        Arsenal.updateTeamInformation(" UpdateTeam ", 1886, 18, 15);
        System.out.println("After update :");
        Arsenal.displayTeamInfo();

        // INSERT TEAM BY HashTable

        TeamHashTable teamHashTable = new TeamHashTable(18);

        teamHashTable.insert(Galatasaray);
        teamHashTable.insert(Fenerbahce);
        teamHashTable.insert(Besiktas);
        teamHashTable.insert(Tottenham);

        //  SEARCH FOR TEAM  IN HashTable

        teamHashTable.displayHashTeam(1905); // Galatasaray inserted
        teamHashTable.displayHashTeam(1907); // Fenerbahçe inserted
        teamHashTable.displayHashTeam(1903); // Besiktas inserted
        teamHashTable.displayHashTeam(1886); // Arsenal not inserted

        // INSERT PLAYER BY HashTable

        HashTablePlayer hashTablePlayer = new HashTablePlayer(100);

        hashTablePlayer.insertPlayer(rice);
        hashTablePlayer.insertPlayer(haaland);
        hashTablePlayer.insertPlayer(saka);
        hashTablePlayer.insertPlayer(courtois);


        // SEARCH PLAYER BY HashTable

        hashTablePlayer.displayHashPlayer(25); // rice inserted
        hashTablePlayer.displayHashPlayer(34); // haaland inserted
        hashTablePlayer.displayHashPlayer(26); // saka inserted
        hashTablePlayer.displayHashPlayer(117); // Barella not inserted



    }

}

