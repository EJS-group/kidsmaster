package com.kids.kidap

import androidx.compose.ui.graphics.Color

data class Category(
    val title: String,
    val description: String,
    val iconRes: String,
    val items: List<GameItem>,
    val gradientColors: List<Color>,
    val badge: String? = null
)

data class GameItem(
    val id: String,
    val name: String,
    val imagePath: String,
    val soundPath: String,
    val spellingSoundPaths: List<String> = emptyList(),
    val word: String = name,
    val description: String? = null
)

object GameData {
    val categories = listOf(
        Category(
            title = "Sound Games",
            description = "Learn letters, sounds and improve listening skills",
            iconRes = "images/logo/abc.png",
            items = listOf(
                GameItem("a", "Apple", "images/a-z/apple.png", "sounds/alphabet name/A.mp3", word = "Apple", description = "A sweet red fruit that keeps the doctor away!"),
                GameItem("b", "Ball", "images/a-z/ball.png", "sounds/alphabet name/B.mp3", word = "Ball", description = "A round object used in many fun games!"),
                GameItem("c", "Cat", "images/a-z/cat.png", "sounds/alphabet name/C.mp3", word = "Cat", description = "A fluffy pet that says Meow!"),
                GameItem("d", "Dog", "images/a-z/dog.png", "sounds/alphabet name/D.mp3", word = "Dog", description = "Man's best friend that loves to play fetch!"),
                GameItem("e", "Elephant", "images/a-z/elephant.png", "sounds/alphabet name/E.mp3", word = "Elephant", description = "The largest land animal with a very long trunk!"),
                GameItem("f", "Fish", "images/a-z/fish.png", "sounds/alphabet name/F.mp3", word = "Fish", description = "A creature that lives and swims underwater!"),
                GameItem("g", "Goat", "images/a-z/goat.png", "sounds/alphabet name/G.mp3", word = "Goat", description = "A curious animal with horns that loves to climb!"),
                GameItem("h", "Hat", "images/a-z/hat.png", "sounds/alphabet name/H.mp3", word = "Hat", description = "Something you wear on your head to stay cool!"),
                GameItem("i", "Ice Cream", "images/a-z/ice cream.png", "sounds/alphabet name/I.mp3", word = "Ice Cream", description = "A cold and sweet treat in many yummy flavors!"),
                GameItem("j", "Jug", "images/a-z/jug.png", "sounds/alphabet name/J.mp3", word = "Jug", description = "A container used to hold and pour water or juice!"),
                GameItem("k", "Kite", "images/a-z/kite.png", "sounds/alphabet name/K.mp3", word = "Kite", description = "A toy that flies high in the sky with the wind!"),
                GameItem("l", "Lion", "images/a-z/lion.png", "sounds/alphabet name/L.mp3", word = "Lion", description = "The king of the jungle with a mighty roar!"),
                GameItem("m", "Monkey", "images/a-z/monkey.png", "sounds/alphabet name/M.mp3", word = "Monkey", description = "A playful animal that loves to swing on trees!"),
                GameItem("n", "Nest", "images/a-z/nest.png", "sounds/alphabet name/N.mp3", word = "Nest", description = "A cozy home built by birds for their eggs!"),
                GameItem("o", "Owl", "images/a-z/owl.png", "sounds/alphabet name/O.mp3", word = "Owl", description = "A wise bird that stays awake and hunts at night!"),
                GameItem("p", "Parrot", "images/a-z/parrot.png", "sounds/alphabet name/P.mp3", word = "Parrot", description = "A colorful bird that can copy human sounds!"),
                GameItem("q", "Queen", "images/a-z/queen.png", "sounds/alphabet name/Q.mp3", word = "Queen", description = "A lady ruler who wears a beautiful crown!"),
                GameItem("r", "Rabbit", "images/a-z/rabbit.png", "sounds/alphabet name/R.mp3", word = "Rabbit", description = "A hop-happy animal with long ears and a soft tail!"),
                GameItem("s", "Sun", "images/a-z/sun.png", "sounds/alphabet name/S.mp3", word = "Sun", description = "A bright star that gives us light and warmth!"),
                GameItem("t", "Tiger", "images/a-z/tiger.png", "sounds/alphabet name/T.mp3", word = "Tiger", description = "A big cat with orange fur and black stripes!"),
                GameItem("u", "Umbrella", "images/a-z/umbrella.png", "sounds/alphabet name/U.mp3", word = "Umbrella", description = "Protects you from the rain and keeps you dry!"),
                GameItem("v", "Van", "images/a-z/van.png", "sounds/alphabet name/V.mp3", word = "Van", description = "A large vehicle for carrying family and friends!"),
                GameItem("w", "Watch", "images/a-z/watch.png", "sounds/alphabet name/W.mp3", word = "Watch", description = "A tiny clock you wear on your wrist to see time!"),
                GameItem("x", "Xylophone", "images/a-z/xylophone.png", "sounds/alphabet name/X.mp3", word = "Xylophone", description = "A musical instrument you hit with mallets!"),
                GameItem("y", "Yak", "images/a-z/yak.png", "sounds/alphabet name/Y.mp3", word = "Yak", description = "A long-haired animal found in cold mountains!"),
                GameItem("z", "Zebra", "images/a-z/zebra.png", "sounds/alphabet name/Z.mp3", word = "Zebra", description = "A wild horse with black and white stripes!")
            ),
            gradientColors = listOf(Color(0xFFFFF9C4), Color(0xFFFFE082), Color(0xFFFFB74D)),
            badge = "NEW"
        ),
        Category(
            title = "Animal Games",
            description = "Explore animals and learn amazing facts",
            iconRes = "images/logo/lion logo.png",
            items = listOf(
                GameItem("lion", "Lion", "images/animals/lion.png", "sounds/animals sound/lion.mp3", description = "The king of the jungle with a mighty roar!"),
                GameItem("cat", "Cat", "images/animals/cat.png", "sounds/animals sound/cat.mp3", description = "A fluffy pet that says Meow!"),
                GameItem("dog", "Dog", "images/animals/dog.png", "sounds/animals sound/dog.mp3", description = "Man's best friend that loves to play fetch!"),
                GameItem("monkey", "Monkey", "images/animals/monkey.png", "sounds/animals sound/monkey.mp3", description = "A playful animal that loves to swing on trees!"),
                GameItem("wolf", "Wolf", "images/animals/wolf.png", "sounds/animals sound/wolf.mp3", description = "A wild animal that looks like a dog and lives in packs!"),
                GameItem("elephant", "Elephant", "images/animals/elephant.png", "sounds/animals sound/Elephant.mp3", description = "The largest land animal with a very long trunk!"),
                GameItem("bull", "Bull", "images/animals/bull.png", "sounds/animals sound/bull.mp3", description = "A strong male animal with horns!"),
                GameItem("buffalo", "Buffalo", "images/animals/baffalo.png", "sounds/animals sound/baffalo.mp3", description = "A large animal with flat horns often found near water!")
            ),
            gradientColors = listOf(Color(0xFFE8F5E9), Color(0xFFC8E6C9), Color(0xFF81C784))
        ),
        Category(
            title = "Bird Games",
            description = "Meet beautiful birds and hear their songs",
            iconRes = "images/logo/birds logo.png",
            items = listOf(
                GameItem("parrot", "Parrot", "images/birds/parrot.png", "sounds/birds sound/parrot1.mp3", description = "A colorful bird that can copy human sounds!"),
                GameItem("crow", "Crow", "images/birds/crow.png", "sounds/birds sound/crow1.mp3", description = "A clever black bird that lives almost everywhere!"),
                GameItem("sparrow", "Sparrow", "images/birds/sparrow.png", "sounds/birds sound/sparrow1.mp3", description = "A small, chirpy bird often seen in gardens!"),
                GameItem("owl", "Owl", "images/birds/owl.png", "sounds/birds sound/owl1.mp3", description = "A wise bird that stays awake and hunts at night!"),
                GameItem("peacock", "Peacock", "images/birds/peacock.png", "sounds/birds sound/peacock1.mp3", description = "A magnificent bird with a fan of beautiful tail feathers!"),
                GameItem("pigeon", "Pigeon", "images/birds/pigeon.png", "sounds/birds sound/pigeon1.mp3", description = "A gentle bird often seen in city squares and parks!"),
                GameItem("hen", "Hen", "images/birds/hen.png", "sounds/birds sound/hen1.mp3", description = "A farm bird that provides us with fresh eggs!"),
                GameItem("woodpecker", "Woodpecker", "images/birds/woodpecker.png", "sounds/birds sound/woodpecker1.mp3", description = "A bird that taps on trees to find insects to eat!")
            ),
            gradientColors = listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB), Color(0xFF90CAF9))
        ),
        Category(
            title = "Fruit Games",
            description = "Sweet, healthy and delicious fruits to learn",
            iconRes = "images/logo/fruitcards.png",
            items = listOf(
                GameItem("apple", "Apple", "images/fruits/apple.png", "sounds/fruit name/apple.mp3", description = "Crunchy and sweet! An apple a day keeps the doctor away."),
                GameItem("orange", "Orange", "images/fruits/orange.png", "sounds/fruit name/orange.mp3", description = "Juicy and citrusy, full of Vitamin C!"),
                GameItem("grapes", "Grapes", "images/fruits/grapes.png", "sounds/fruit name/grapes.mp3", description = "Small, round and sweet clusters of joy!"),
                GameItem("banana", "Banana", "images/fruits/banana.png", "sounds/fruit name/banana.mp3", description = "A soft, yellow fruit that is easy to peel and eat."),
                GameItem("mango", "Mango", "images/fruits/mango.png", "sounds/fruit name/mango.mp3", description = "The king of fruits! Sweet, pulpy and delicious."),
                GameItem("pineapple", "Pineapple", "images/fruits/pineapple.png", "sounds/fruit name/pineapple.mp3", description = "A tropical fruit with a spiky skin and sweet inside."),
                GameItem("watermelon", "Watermelon", "images/fruits/watermelon.png", "sounds/fruit name/watermelon.mp3", description = "Big, green outside and red inside. Perfect for summer!"),
                GameItem("strawberry", "Strawberry", "images/fruits/strawberry.png", "sounds/fruit name/strawberry.mp3", description = "A red, heart-shaped fruit with seeds on the outside."),
                GameItem("blueberry", "Blueberry", "images/fruits/blueberry.png", "sounds/fruit name/blueberry.mp3", description = "Small blue berries that are super healthy!"),
                GameItem("cherry", "Cherry", "images/fruits/cherry.png", "sounds/fruit name/cherry.mp3", description = "Tiny, round red fruits often found on top of cakes!"),
                GameItem("papaya", "Papaya", "images/fruits/papaya.png", "sounds/fruit name/papaya.mp3", description = "A tropical fruit with orange flesh and black seeds."),
                GameItem("pomegranate", "Pomegranate", "images/fruits/pomegranate.png", "sounds/fruit name/pomegranate.mp3", description = "Full of juicy red seeds like tiny rubies!"),
                GameItem("lemon", "Lemon", "images/fruits/lemon.png", "sounds/fruit name/lemon.mp3", description = "A yellow, sour fruit used to make refreshing juice!"),
                GameItem("pear", "Pear", "images/fruits/pear.png", "sounds/fruit name/pear.mp3", description = "A bell-shaped fruit that is sweet and juicy."),
                GameItem("kiwi", "Kiwi", "images/fruits/kiwi.png", "sounds/fruit name/kiwi.mp3", description = "A small, fuzzy fruit with bright green inside!"),
                GameItem("guava", "Guava", "images/fruits/guava.png", "sounds/fruit name/guava.mp3", description = "A tropical fruit with a unique smell and sweet taste."),
                GameItem("plum", "Plum", "images/fruits/plum.png", "sounds/fruit name/plum.mp3", description = "A smooth-skinned fruit that can be sweet or tart."),
                GameItem("peach", "Peach", "images/fruits/peach.png", "sounds/fruit name/peach.mp3", description = "A fuzzy-skinned fruit with a sweet, juicy center."),
                GameItem("avocado", "Avocado", "images/fruits/avocado.png", "sounds/fruit name/avocado.mp3", description = "A creamy green fruit that is very healthy for you!"),
                GameItem("fig", "Fig", "images/fruits/fig.png", "sounds/fruit name/fig.mp3", description = "A unique fruit with a soft texture and tiny seeds.")
            ),
            gradientColors = listOf(Color(0xFFFCE4EC), Color(0xFFF8BBD0), Color(0xFFF06292))
        ),
        Category(
            title = "Vegetable Games",
            description = "Healthy greens and more for growing kids",
            iconRes = "images/logo/vegetablecard.png",
            items = listOf(
                GameItem("carrot", "Carrot", "images/vegitables/carrot.png", "sounds/vegitables name/carrot.mp3", description = "Orange and crunchy! Good for your eyesight."),
                GameItem("potato", "Potato", "images/vegitables/potato.png", "sounds/vegitables name/potato.mp3", description = "The most versatile vegetable! Can be mashed or fried."),
                GameItem("tomato", "Tomato", "images/vegitables/tomato.png", "sounds/vegitables name/tomato.mp3", description = "Red and juicy! Used in salads and sauces."),
                GameItem("onion", "Onion", "images/vegitables/onion.png", "sounds/vegitables name/onion.mp3", description = "Layered vegetable that adds flavor to every dish!"),
                GameItem("cabbage", "Cabbage", "images/vegitables/cabbage.png", "sounds/vegitables name/cabbage.mp3", description = "Leafy green vegetable that grows in tight heads."),
                GameItem("cauliflower", "Cauliflower", "images/vegitables/cauliflower.png", "sounds/vegitables name/cauliflower.mp3", description = "Looks like a white cloud made of florets!"),
                GameItem("eggplant", "Eggplant", "images/vegitables/eggplant.png", "sounds/vegitables name/eggplant.mp3", description = "A shiny purple vegetable also known as Brinjal."),
                GameItem("capsicum", "Capsicum", "images/vegitables/capsicum.png", "sounds/vegitables name/capsicum.mp3", description = "Bell peppers that come in green, red, and yellow!"),
                GameItem("cucumber", "Cucumber", "images/vegitables/cucumber.png", "sounds/vegitables name/cucumber.mp3", description = "Cool and crunchy, perfect for a healthy salad!"),
                GameItem("pumpkin", "Pumpkin", "images/vegitables/pumpkin.png", "sounds/vegitables name/pumpkin.mp3", description = "Big, orange and round! Often seen at Halloween."),
                GameItem("radish", "Radish", "images/vegitables/radish.png", "sounds/vegitables name/radish.mp3", description = "A crunchy root vegetable that can be white or red."),
                GameItem("beetroot", "Beetroot", "images/vegitables/beetroot.png", "sounds/vegitables name/beetroot.mp3", description = "Deep red vegetable that is very healthy for blood!"),
                GameItem("spinach", "Spinach", "images/vegitables/spinach.png", "sounds/vegitables name/spinach.mp3", description = "Leafy greens that make you strong like Popeye!"),
                GameItem("peas", "Peas", "images/vegitables/peas.png", "sounds/vegitables name/peas.mp3", description = "Tiny green balls that hide in a pod!"),
                GameItem("bittergourd", "Bitter Gourd", "images/vegitables/bittergourd.png", "sounds/vegitables name/bittergourd.mp3", description = "A bumpy green vegetable that is bitter but healthy!"),
                GameItem("ladiesfinger", "Ladies Finger", "images/vegitables/ladiesfinger.png", "sounds/vegitables name/ladiesfinger.mp3", description = "Also called Okra, it looks like long green fingers!"),
                GameItem("mushroom", "Mushroom", "images/vegitables/mushroom.png", "sounds/vegitables name/mushroom.mp3", description = "Small umbrella-shaped fungi that are tasty to eat."),
                GameItem("broccoli", "Broccoli", "images/vegitables/broccoli.png", "sounds/vegitables name/broccoli.mp3", description = "Looks like tiny green trees! Very healthy."),
                GameItem("ginger", "Ginger", "images/vegitables/ginger.png", "sounds/vegitables name/ginger.mp3", description = "A spicy root used to add flavor and for health!"),
                GameItem("garlic", "Garlic", "images/vegitables/garlic.png", "sounds/vegitables name/garlic.mp3", description = "Strong smelling cloves that make food yummy!")
            ),
            gradientColors = listOf(Color(0xFFE8F5E9), Color(0xFFC8E6C9), Color(0xFFA5D6A7))
        ),
        Category(
            title = "Shape Games",
            description = "Learn basic shapes and geometry with fun",
            iconRes = "images/logo/shapes.png",
            items = listOf(
                GameItem("circle", "Circle", "images/shapes/Circle.png", "sounds/shapes/Circle.mp3", description = "Round like a wheel or a full moon!"),
                GameItem("triangle", "Triangle", "images/shapes/Triangle.png", "sounds/shapes/Triangle.mp3", description = "Has three sides and three corners!"),
                GameItem("square", "Square", "images/shapes/Square.png", "sounds/shapes/Square.mp3", description = "Has four equal sides and four corners!"),
                GameItem("rectangle", "Rectangle", "images/shapes/Rectangle.png", "sounds/shapes/Rectangle.mp3", description = "Like a square but two sides are longer!"),
                GameItem("pentagon", "Pentagon", "images/shapes/Pentagon.png", "sounds/shapes/Pentagon.mp3", description = "A shape with five sides and five corners!"),
                GameItem("hexagon", "Hexagon", "images/shapes/Hexagon.png", "sounds/shapes/Hexagon.mp3", description = "A shape with six sides, like a honey bee's cell!"),
                GameItem("oval", "Oval", "images/shapes/Oval.png", "sounds/shapes/Oval.mp3", description = "Like a circle but stretched out like an egg!"),
                GameItem("cube", "Cube", "images/shapes/Cube.png", "sounds/shapes/Cube.mp3", description = "A 3D shape like a dice or a block!"),
                GameItem("cylinder", "Cylinder", "images/shapes/Cylinder.png", "sounds/shapes/Cylinder.mp3", description = "Like a soda can or a rolling pin!"),
                GameItem("sphere", "Sphere", "images/shapes/Sphere.png", "sounds/shapes/Sphere.mp3", description = "A 3D circle like a ball or the Earth!"),
                GameItem("cone", "Cone", "images/shapes/Cone.png", "sounds/shapes/Cone.mp3", description = "Like a party hat or an ice cream cone!"),
                GameItem("octagon", "Octagon", "images/shapes/Octagon.png", "sounds/shapes/Octagon.mp3", description = "A shape with eight sides, like a stop sign!"),
                GameItem("trapezoid", "Trapezoid", "images/shapes/Trapezoid.png", "sounds/shapes/Trapezoid.mp3", description = "A four-sided shape with only two parallel sides."),
                GameItem("parallelogram", "Parallelogram", "images/shapes/Parallelogram.png", "sounds/shapes/Parallelogram.mp3", description = "A slanted rectangle where opposite sides are parallel."),
                GameItem("rhombus", "Rhombus", "images/shapes/Rhombus.png", "sounds/shapes/Rhombus.mp3", description = "Like a diamond shape with four equal sides!")
            ),
            gradientColors = listOf(Color(0xFFFFF3E0), Color(0xFFFFE0B2), Color(0xFFFFCC80))
        ),
        Category(
            title = "Fish Games",
            description = "Dive into the ocean and meet aquatic friends",
            iconRes = "images/logo/fish logo.png",
            items = listOf(
                GameItem("crab", "Crab", "images/fishes/Crab.jpeg", "sounds/fish/crab.wav", description = "A creature with a hard shell and two pincers!"),
                GameItem("tuna", "Tuna", "images/fishes/tuna.jpeg", "sounds/fish/tuna.wav", description = "A fast-swimming fish found in the deep ocean."),
                GameItem("jellyfish", "Jellyfish", "images/fishes/jellyfish.jpeg", "sounds/fish/jellyfish.wav", description = "A wobbly, clear creature that floats in the water!"),
                GameItem("shark", "Shark", "images/fishes/Shark.jpeg", "sounds/fish/shark.wav", description = "A powerful predator of the ocean with sharp teeth!"),
                GameItem("lobster", "Lobster", "images/fishes/Lobster.jpeg", "sounds/fish/lobster.wav", description = "A sea animal with a hard shell and long antennae."),
                GameItem("dolphin", "Dolphin", "images/fishes/Dolphin.jpeg", "sounds/fish/dolphin.wav", description = "A smart and friendly mammal that loves to jump!"),
                GameItem("prawn", "Prawn", "images/fishes/prawn.jpeg", "sounds/fish/prawn.wav", description = "Small, tasty shellfish that live in the water."),
                GameItem("seahorse", "Seahorse", "images/fishes/seahorse.jpeg", "sounds/fish/seahorse.wav", description = "A tiny fish that looks like a horse and swims upright!"),
                GameItem("octopus", "Octopus", "images/fishes/Octopus.jpeg", "sounds/fish/octopus.wav", description = "A clever creature with eight long arms!"),
                GameItem("skater", "Skater", "images/fishes/Skater.jpeg", "sounds/fish/skater.wav", description = "A unique fish that glides through the water."),
                GameItem("kingmackerel", "King Mackerel", "images/fishes/kingmackerel.jpeg", "sounds/fish/kingmackerel.wav", description = "A large, silver fish known for its speed."),
                GameItem("sardine", "Sardine", "images/fishes/Sardine.jpeg", "sounds/fish/sardine.wav", description = "Small oily fish that swim in huge schools!"),
                GameItem("starfish", "Starfish", "images/fishes/starfish.jpeg", "sounds/fish/starfish.wav", description = "A star-shaped creature that lives on the ocean floor!")
            ),
            gradientColors = listOf(Color(0xFFE0F7FA), Color(0xFFB2EBF2), Color(0xFF80DEEA))
        ),
        Category(
            title = "World Wonders",
            description = "Discover the most amazing places on Earth",
            iconRes = "images/logo/wonders logo.png",
            items = listOf(
                GameItem("tajmahal", "Taj Mahal", "nature/Taj Mahal.png", "sounds/wonders/Taj Mahal.wav", word = "Taj Mahal", description = "A beautiful white marble monument in India."),
                GameItem("greatwall", "Great Wall of China", "nature/Great Wall of China.png", "sounds/wonders/Great Wall of China.wav", word = "Great Wall of China", description = "A massive wall built across northern China."),
                GameItem("machupicchu", "Machu Picchu", "nature/Machu Picchu.png", "sounds/wonders/Machu Picchu.wav", word = "Machu Picchu", description = "An ancient Inca city high in the mountains of Peru."),
                GameItem("christ", "Christ the Redeemer", "nature/Christ the Redeemer.png", "sounds/wonders/Christ the Redeemer.wav", word = "Christ the Redeemer", description = "A giant statue of Jesus in Rio de Janeiro, Brazil."),
                GameItem("colosseum", "Colosseum", "nature/Colosseum.png", "sounds/wonders/Colosseum.wav", word = "Colosseum", description = "A huge ancient amphitheater in Rome, Italy."),
                GameItem("petra", "Petra", "nature/Petra.png", "sounds/wonders/Petra.wav", word = "Petra", description = "An ancient city carved into red rocks in Jordan."),
                GameItem("chichenitza", "Chichen Itza", "nature/Chichen Itza.png", "sounds/wonders/Chichen Itza.wav", word = "Chichen Itza", description = "A large ancient Mayan city in Mexico.")
            ),
            gradientColors = listOf(Color(0xFFFFF3E0), Color(0xFFFFE0B2), Color(0xFFFFB74D))
        ),
        Category(
            title = "Geography",
            description = "Discover nature and the world around us",
            iconRes = "images/logo/nature.png",
            items = listOf(
                GameItem("river", "River", "nature/river.jpg", "sounds/nature/river.wav", description = "A natural flowing watercourse, usually freshwater."),
                GameItem("mountain", "Mountain", "nature/mountain.jpg", "sounds/nature/mountain.wav", description = "A large landform that rises high above its surroundings.")
            ),
            gradientColors = listOf(Color(0xFFE1F5FE), Color(0xFFB3E5FC), Color(0xFF81D4FA))
        )
    )
}