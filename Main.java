interface ICelestialBody {
    public void move(float velocityX, float velocityY);
}

abstract class APlanet implements ICelestialBody {
    protected float x, y;

    public String name = "APlanet";
    public boolean isHabitable;
    public float mass;

    public abstract void revolveStar(AStar star);

    public APlanet(String name) {
        this.name = name;
    }
}

abstract class AStar implements ICelestialBody {
    protected float x, y;

    public String name = "AStar";
    public float mass;

    public abstract void attractOther(AStar star);

    public AStar(String name) {
        this.name = name;
    }
}

class IceGiant extends APlanet {
    public int density;

    public IceGiant(String name) {
        super(name);
    }

    public void move(float velocityX, float velocityY) {
        this.x += velocityX / density;
        this.y += velocityY / density;
    }

    public void revolveStar(AStar star) {
        var deg = Math.atan2(star.x - this.x, star.y - this.y) / density;

        float newX = (float)(this.x * Math.cos(deg)) - (float)(this.y * Math.sin(deg));
        float newY = (float)(this.y * Math.cos(deg)) + (float)(this.x * Math.sin(deg));

        this.x = newX;
        this.y = newY;
    }
}

class GasGiant extends APlanet {
    public int temprature;

    public GasGiant(String name) {
        super(name);
    }

    public void move(float velocityX, float velocityY) {
        this.x += velocityX * temprature;
        this.y += velocityY * temprature;
    }

    public void revolveStar(AStar star) {
        var deg = Math.atan2(star.x - this.x, star.y - this.y) * temprature;

        float newX = (float)(this.x * Math.cos(deg)) - (float)(this.y * Math.sin(deg));
        float newY = (float)(this.y * Math.cos(deg)) + (float)(this.x * Math.sin(deg));

        this.x = newX;
        this.y = newY;
    }
}

class WhiteDwarft extends AStar {
    public WhiteDwarft(String name) {
        super(name);
    }

    public void move(float velocityX, float velocityY) {
        this.x += velocityX * 2;
        this.y += velocityY * 2;
    }

    public void attractOther(AStar star) {
        float vX = (this.x - star.x) * 0.1f;
        float vY = (this.y - star.y) * 0.1f;

        star.x += vX;
        star.y += vY;
    }
}

class BrownDwarft extends AStar {
    public BrownDwarft(String name) {
        super(name);
    }

    public void move(float velocityX, float velocityY) {
        this.x += velocityX * 1.2f;
        this.y += velocityY * 1.2f;
    }

    public void attractOther(AStar star) {
        float vX = (this.x - star.x) * 0.01f;
        float vY = (this.y - star.y) * 0.01f;

        star.x += vX;
        star.y += vY;
    }
}

void main()
{
    var stars = new AStar[2];
    var planets = new APlanet[4];

    stars[0] = new WhiteDwarft("Whitey-A0");
    stars[0].x = 50;
    stars[0].y = 50;

    stars[1] = new BrownDwarft("Brownie-C0");
    stars[1].x = 25;
    stars[1].y = 25;

    planets[0] = new GasGiant("Whitey-A1");
    planets[0].x = 60;
    planets[0].y = 60;

    planets[1] = new IceGiant("Whitey-A2");
    planets[1].x = 70;
    planets[1].y = 70;

    planets[2] = new GasGiant("Brownie-A1");
    planets[2].x = 80;
    planets[2].y = 80;

    planets[3] = new IceGiant("Brownie-A2");
    planets[3].x = 90;
    planets[3].y = 90;

    for (int s = 0; s < 2; s++) {
        System.out.printf("Iterasi-%d\n", s + 1);
        for (int i = 0; i < 2; i++) {
            stars[i].attractOther(stars[(i + 1) % stars.length]);
            stars[i].move(1, 2);

            System.out.printf("Bintang: %s\n  Lokasi: %.2f, %.2f\n", 
                    stars[i].name, stars[i].x, stars[i].y);
            System.out.printf("  Planet:\n");
            for (int j = 0; j < 2; j++) {
                int idx = ((i * 2) + j) % planets.length;
                planets[idx].revolveStar(stars[i]);
                planets[idx].move(2, 2);

                System.out.printf("    %s\n", planets[idx].name);
            }
        }
    }
}
