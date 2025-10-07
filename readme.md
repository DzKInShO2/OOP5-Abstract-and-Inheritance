# Penjelasan Kode

## Interface

```
interface ICelestialBody {
    public void move(float velocityX, float velocityY);
}
```

Kode di atas merupakan penerapan `interface` pada kode yang dibuat. Interface tersebut merupakan penggambaran *celestial body* atau objek angkasa, dimana setiap objek angkasa pasti akan bergerak oleh karena itu ada fungsi `move()`.

## Abstract Class
```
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
```

Kelas di atas merupakan kelas `abstract` yang mengimplementasikan `interface ICelestialBody`, namun karena kelas tersebut merupakan abstrak jadi tidak perlu diimplementasikan langsung tapi akan diimplementasikan pada kelas pewarisnya.

Kelas tersebut memiliki metode `abstract revolveStar` dan metode konstruktor `APlanet` yang akan dipanggil pada anaknya.

```
abstract class AStar implements ICelestialBody {
    protected float x, y;

    public String name = "AStar";
    public float mass;

    public abstract void attractOther(AStar star);

    public AStar(String name) {
        this.name = name;
    }
}
```

Kelas di atas merupakan kelas `abstract` yang mengimplementasikan `interface ICelestialBody`, namun karena kelas tersebut merupakan abstrak jadi tidak perlu diimplementasikan langsung tapi akan diimplementasikan pada kelas pewarisnya.

Kelas tersebut memiliki metode `abstract attractOther` dan metode konstruktor `AStar` yang akan dipanggil pada anaknya.

## Class
```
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
```

```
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
```

Di atas merupakan kelas-kelas yang mewarisi kelas `abstract APlanet` artinya kelas-kelas tersebut harus mengimplementasikan metode `move` dari `ICelestialBody` dan `revolveStar` dari `APlanet`.

```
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
```

```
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
```

Di atas merupakan kelas-kelas yang mewarisi kelas `abstract AStar` artinya kelas-kelas tersebut harus mengimplementasikan metode `move` dari `ICelestialBody` dan `attractOther` dari `AStar`.

## Main
```
    var stars = new AStar[2];
    var planets = new APlanet[4];

    stars[0] = new WhiteDwarft("Whitey-A0");
    ...
    stars[1] = new BrownDwarft("Brownie-C0");
    ...
    planets[0] = new GasGiant("Whitey-A1");
    ...
    planets[1] = new IceGiant("Whitey-A2");
    ...
    planets[2] = new GasGiant("Brownie-A1");
    ...
    planets[3] = new IceGiant("Brownie-A2");
    ...
```

Pada cuplikan kode main di atas terlihat penggunaan array of `object` pada dua baris awal kode, dimana dibuat array `stars` berisi 2 buah objek bertipe `AStar`(bukan hanya menerima kelas `AStar`, tapi juga kelas yang mewarisi `AStar`) dan juga array `planets` berisi 4 buah objek bertipe `APlanet` (bukan hanya menerima kelas `APlanet`, tapi juga kelas yang mewarisi `APlanet`).
