import java.util.ArrayList;

public class Grasshopper extends Queen {
    Grasshopper(Board board, TilePosition pos, PieceColor pc) {
        super(board, pos, pc);
    }

    @Override
    ArrayList<TilePosition> computeAttacks() {
        ArrayList<TilePosition> attack = new ArrayList<>();
        for (TilePosition dir : getDirections()){
            TilePosition jump = getTilePosition().add(dir);
            while (jump.isLegal()&&isFree(jump)){
                jump = jump.add(dir);
            }
            if (!jump.isLegal()) continue;
            TilePosition landing = jump.add(dir);
            if (isLegitimateTarget(landing)) attack.add(landing);
        }
        return attack;
    }
}
