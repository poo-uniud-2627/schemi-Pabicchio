// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno mio = partita.getTurno();
        Mossa validaQualunque = null;

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        Mossa mossa = new Mossa(rg, cg, r, c);
                        if (validaQualunque == null) validaQualunque = mossa;
                        if (vinceLaPartita(partita, mossa, mio)) return mossa;
                    }
                }
            }
        }

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        Mossa mossa = new Mossa(rg, cg, r, c);
                        if (vinceIlPiccolo(partita, mossa, mio)) return mossa;
                    }
                }
            }
        }

        Segno avversario = mio.altro();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        Mossa mossa = new Mossa(rg, cg, r, c);
                        if (vinceIlPiccolo(partita, mossa, avversario)) return mossa;
                    }
                }
            }
        }

        return validaQualunque;
    }

    private boolean vinceIlPiccolo(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> piccola = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno presente = partita.get(
                        mossa.rigaGrande(), mossa.colonnaGrande(), r, c);
                if (presente != null) piccola.metti(r, c, presente);
            }
        }
        piccola.metti(mossa.riga(), mossa.colonna(), segno);
        return piccola.tris() == segno;
    }

    private boolean vinceLaPartita(UltimateTris partita, Mossa mossa, Segno segno) {
        if (!vinceIlPiccolo(partita, mossa, segno)) return false;

        Griglia<Segno> grande = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno vincitore = partita.getVincitore(rg, cg);
                if (vincitore != null) grande.metti(rg, cg, vincitore);
            }
        }
        grande.metti(mossa.rigaGrande(), mossa.colonnaGrande(), segno);
        return grande.tris() == segno;
    }
}
