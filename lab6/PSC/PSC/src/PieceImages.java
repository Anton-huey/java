// This class is no longer used

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class PieceImages {
    BufferedImage BB, BK, BN, BP, BQ, BR,BG, WB, WK, WN, WP, WQ, WR,WG;
    PieceImages () {
        //originals are here: String url = "https://upload.wikimedia.org/wikipedia/commons/2/28/Chess_nlt60.png";
        // But we'll use local files instead.

        try {
            BB = ImageIO.read(getClass().getResourceAsStream("Pieces/BB.png"));
            BK = ImageIO.read(getClass().getResourceAsStream("Pieces/BK.png"));
            BN = ImageIO.read(getClass().getResourceAsStream("Pieces/BN.png"));
            BP = ImageIO.read(getClass().getResourceAsStream("Pieces/BP.png"));
            BQ = ImageIO.read(getClass().getResourceAsStream("Pieces/BQ.png"));
            BR = ImageIO.read(getClass().getResourceAsStream("Pieces/BR.png"));
            BG = ImageIO.read(getClass().getResourceAsStream("Pieces/BG.png"));

            WB = ImageIO.read(getClass().getResourceAsStream("Pieces/WB.png"));
            WK = ImageIO.read(getClass().getResourceAsStream("Pieces/WK.png"));
            WN = ImageIO.read(getClass().getResourceAsStream("Pieces/WN.png"));
            WP = ImageIO.read(getClass().getResourceAsStream("Pieces/WP.png"));
            WQ = ImageIO.read(getClass().getResourceAsStream("Pieces/WQ.png"));
            WR = ImageIO.read(getClass().getResourceAsStream("Pieces/WR.png"));
            WG = ImageIO.read(getClass().getResourceAsStream("Pieces/WG.png"));


        } catch (Exception e) {
            System.out.println("Failed to load image");
            System.out.println(e.getMessage());
        }
    }

    BufferedImage getBlackImage(PieceType pt) {
        switch (pt) {
            case BISHOP:
                return BB;
            case KING:
                return BK;
            case KNIGHT:
                return BN;
            case PAWN:
                return BP;
            case QUEEN:
                return BQ;
            case ROOK:
                return BR;
            case GRASSHOPPER:
                return BG;
        };
        return null;
    }

    BufferedImage getWhiteImage(PieceType pt){
        switch (pt) {
            case BISHOP:
                return WB;
            case KING:
                return WK;
            case KNIGHT:
                return WN;
            case PAWN:
                return WP;
            case QUEEN:
                return WQ;
            case ROOK:
                return WR;
            case GRASSHOPPER:
                return WG;
        };
        return null;    // ow java complains there is no return statement
    }

    BufferedImage getImage(PieceType pt, PieceColor pc) {
        if (pc == PieceColor.White) return getWhiteImage(pt);
        else return getBlackImage(pt);
    }
}
