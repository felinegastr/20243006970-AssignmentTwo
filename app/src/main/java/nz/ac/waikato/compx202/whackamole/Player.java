package nz.ac.waikato.compx202.whackamole;

import android.content.Context;
import android.graphics.drawable.Drawable;

public class Player {
    public enum AvatarColour {
        GREY(R.drawable.img_grey_mole, R.string.avatar_grey),
        BLUE(R.drawable.img_blue_mole, R.string.avatar_blue),
        ORANGE(R.drawable.img_orange_mole, R.string.avatar_orange),
        GREEN(R.drawable.img_green_mole, R.string.avatar_green),
        PURPLE(R.drawable.img_purple_mole, R.string.avatar_purple),
        PINK(R.drawable.img_pink_mole, R.string.avatar_pink);

        private final int imageId;
        private final int labelId;

        AvatarColour(int imageId, int labelId) {
            this.imageId = imageId;
            this.labelId = labelId;
        }
    }

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final AvatarColour avatarColour;

    public Player(String name, AvatarColour avatar, int score, Context context) {
        playerName = name;
        playerAvatar = context.getDrawable(avatar.imageId);
        playerScore = score;
        avatarColour = avatar;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        // Give each ImageView its own drawable bounds and callbacks.
        Drawable.ConstantState state = playerAvatar.getConstantState();
        return state == null ? playerAvatar : state.newDrawable().mutate();
    }

    public int getPlayerScore() {
        return playerScore;
    }

    AvatarColour getAvatarColour() {
        return avatarColour;
    }

    public String getAvatarDescription(Context context) {
        return context.getString(R.string.avatar_description, context.getString(avatarColour.labelId));
    }
}
