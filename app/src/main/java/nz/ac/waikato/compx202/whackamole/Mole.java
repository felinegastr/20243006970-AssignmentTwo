package nz.ac.waikato.compx202.whackamole;

import android.widget.ImageView;

public class Mole {
    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
        int description = visible ? R.string.mole_in_hole : R.string.empty_hole;
        imageView.setContentDescription(imageView.getContext().getString(description, index + 1));
    }
}
