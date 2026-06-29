package com.class4evs.engine

import com.class4evs.domain.model.EvsCategory
import com.class4evs.domain.model.EvsLesson

object EvsLessonBank {

    val all: List<EvsLesson> = listOf(
        lesson(
            id = 1,
            title = "Maps & Directions",
            category = EvsCategory.GEOGRAPHY,
            emoji = "🗺️",
            stickerReward = "🧭",
            storyLines = listOf(
                "Aarav's class learns that a map shows places from above, like a bird's view.",
                "North, south, east, and west are the four main directions on a compass.",
                "Aarav uses a school map to find the library, playground, and canteen.",
                "Symbols on maps stand for roads, rivers, schools, and hospitals.",
                "Reading maps and directions helps Aarav explore new places safely."
            ),
            quizQuestion = "What are the four main directions?",
            options = listOf("North, South, East, West", "Up, Down, Left, Right", "Red, Blue, Green, Yellow", "Day, Night, Rain, Sun"),
            correctIndex = 0
        ),
        lesson(
            id = 2,
            title = "India States Intro",
            category = EvsCategory.GEOGRAPHY,
            emoji = "🇮🇳",
            stickerReward = "🏛️",
            storyLines = listOf(
                "India is a large country divided into many states and union territories.",
                "Each state has its own capital city, language, and special culture.",
                "Aarav learns that Kerala is famous for backwaters and Tamil Nadu for temples.",
                "States work together under one national government in New Delhi.",
                "Knowing about states helps Aarav understand India's rich diversity."
            ),
            quizQuestion = "What is India's national capital?",
            options = listOf("New Delhi", "Mumbai", "Kolkata", "Chennai"),
            correctIndex = 0
        ),
        lesson(
            id = 3,
            title = "Forests & Wildlife",
            category = EvsCategory.NATURE,
            emoji = "🌲",
            stickerReward = "🐯",
            storyLines = listOf(
                "Forests are home to trees, plants, animals, birds, and insects.",
                "Tigers, elephants, deer, and monkeys live in Indian forests.",
                "Forests give us oxygen, wood, medicines, and shade.",
                "We must not cut trees carelessly or hunt wild animals.",
                "Protecting forests keeps wildlife safe and Earth healthy."
            ),
            quizQuestion = "Why are forests important?",
            options = listOf("They give oxygen and shelter wildlife", "They are only for cutting wood", "Animals do not live there", "They waste land"),
            correctIndex = 0
        ),
        lesson(
            id = 4,
            title = "Agriculture & Crops",
            category = EvsCategory.NATURE,
            emoji = "🌾",
            stickerReward = "🌽",
            storyLines = listOf(
                "Farmers grow crops like rice, wheat, maize, and vegetables in fields.",
                "Crops need good soil, water, seeds, and sunlight to grow.",
                "Aarav visits a farm and sees farmers ploughing and sowing seeds.",
                "Different crops grow in different seasons across India.",
                "Farmers feed the nation, so we should respect their hard work."
            ),
            quizQuestion = "What do crops need to grow?",
            options = listOf("Soil, water, and sunlight", "Only darkness", "Plastic bags", "Nothing at all"),
            correctIndex = 0
        ),
        lesson(
            id = 5,
            title = "Water Resources",
            category = EvsCategory.NATURE,
            emoji = "💧",
            stickerReward = "🌊",
            storyLines = listOf(
                "Rivers, lakes, ponds, wells, and rain are sources of fresh water.",
                "Water is used for drinking, cooking, bathing, and farming.",
                "Many people in India get water from rivers like the Ganga and Yamuna.",
                "We should not waste water or throw garbage into rivers.",
                "Saving water today helps everyone have enough tomorrow."
            ),
            quizQuestion = "Which is a source of fresh water?",
            options = listOf("River", "Desert sand", "Smoke", "Plastic"),
            correctIndex = 0
        ),
        lesson(
            id = 6,
            title = "Irrigation",
            category = EvsCategory.SOCIETY,
            emoji = "🚿",
            stickerReward = "💦",
            storyLines = listOf(
                "Irrigation means supplying water to crops when rain is not enough.",
                "Farmers use canals, wells, tube wells, and drip systems to irrigate fields.",
                "Aarav sees sprinklers watering a vegetable garden in summer.",
                "Good irrigation helps farmers grow food even in dry seasons.",
                "Water management is important for farming and food security."
            ),
            quizQuestion = "What is irrigation?",
            options = listOf("Supplying water to crops", "Cutting trees", "Building roads", "Making clothes"),
            correctIndex = 0
        ),
        lesson(
            id = 7,
            title = "Industries",
            category = EvsCategory.SOCIETY,
            emoji = "🏭",
            stickerReward = "⚙️",
            storyLines = listOf(
                "Industries make goods like clothes, steel, paper, and medicines.",
                "Factories use machines and workers to produce things we use daily.",
                "Aarav learns that textile mills make fabric and food factories pack biscuits.",
                "Industries provide jobs and help the country's economy grow.",
                "Industries must also control pollution to protect the environment."
            ),
            quizQuestion = "What do industries produce?",
            options = listOf("Goods like clothes and medicines", "Only rain", "Wild animals", "Nothing useful"),
            correctIndex = 0
        ),
        lesson(
            id = 8,
            title = "Transport",
            category = EvsCategory.SOCIETY,
            emoji = "🚌",
            stickerReward = "🚂",
            storyLines = listOf(
                "Buses, trains, cars, bicycles, ships, and aeroplanes help us travel.",
                "Roads connect villages to cities; railways carry goods across India.",
                "Aarav travels to his grandmother's house by train during holidays.",
                "Public transport reduces traffic and saves fuel when many people share it.",
                "Following traffic rules keeps passengers and pedestrians safe."
            ),
            quizQuestion = "Which vehicle travels on railway tracks?",
            options = listOf("Train", "Bicycle", "Ship", "Aeroplane"),
            correctIndex = 0
        ),
        lesson(
            id = 9,
            title = "Communication",
            category = EvsCategory.SOCIETY,
            emoji = "📱",
            stickerReward = "📬",
            storyLines = listOf(
                "Communication means sharing news, ideas, and feelings with others.",
                "Letters, telephones, mobile phones, and the internet help us connect.",
                "Aarav video-calls his cousin who lives in another city.",
                "Newspapers, radio, and television spread information to many people.",
                "Good communication helps families, schools, and communities stay close."
            ),
            quizQuestion = "Which helps people talk to someone far away?",
            options = listOf("Telephone or mobile", "A stone", "A closed book", "A wall"),
            correctIndex = 0
        ),
        lesson(
            id = 10,
            title = "Waste Management",
            category = EvsCategory.CIVICS,
            emoji = "♻️",
            stickerReward = "🗑️",
            storyLines = listOf(
                "Waste includes things we throw away like paper, plastic, and food scraps.",
                "Aarav's school has separate bins for dry waste and wet waste.",
                "Recycling turns old paper, glass, and metal into new products.",
                "Composting kitchen waste makes natural fertilizer for plants.",
                "Managing waste keeps streets clean and protects the environment."
            ),
            quizQuestion = "What should we do with recyclable waste?",
            options = listOf("Put it in the recycling bin", "Burn it in the street", "Throw it in a river", "Bury it anywhere"),
            correctIndex = 0
        ),
        lesson(
            id = 11,
            title = "Disaster Safety",
            category = EvsCategory.CIVICS,
            emoji = "🛡️",
            stickerReward = "🚨",
            storyLines = listOf(
                "Disasters like floods, earthquakes, and cyclones can harm people and property.",
                "Aarav's school practises earthquake drills — drop, cover, and hold on.",
                "During floods, move to higher ground and listen to safety announcements.",
                "An emergency kit with water, torch, and first-aid is useful at home.",
                "Knowing safety steps helps families stay calm and protected."
            ),
            quizQuestion = "What should you do during an earthquake drill at school?",
            options = listOf("Drop, cover, and hold on", "Run around the classroom", "Stand near windows", "Ignore the alarm"),
            correctIndex = 0
        ),
        lesson(
            id = 12,
            title = "Festivals of India",
            category = EvsCategory.SOCIETY,
            emoji = "🪔",
            stickerReward = "🎉",
            storyLines = listOf(
                "India celebrates many festivals like Diwali, Eid, Christmas, Holi, and Pongal.",
                "Festivals bring families together to pray, feast, and share joy.",
                "Aarav decorates his home with lamps during Diwali and shares sweets.",
                "Each festival teaches respect for different religions and cultures.",
                "Celebrating together makes India a land of unity in diversity."
            ),
            quizQuestion = "Why do we celebrate festivals?",
            options = listOf("To share joy and culture", "To skip school forever", "To waste food", "To fight with others"),
            correctIndex = 0
        ),
        lesson(
            id = 13,
            title = "Food Preservation",
            category = EvsCategory.SOCIETY,
            emoji = "🥫",
            stickerReward = "🧊",
            storyLines = listOf(
                "Food preservation keeps food safe to eat for a longer time.",
                "People dry mangoes, pickle vegetables, and store grains in cool, dry places.",
                "Aarav's mother refrigerates milk and freezes leftover curry.",
                "Salt, sugar, and oil help preserve pickles and jams.",
                "Preserving food reduces waste and provides food during off-seasons."
            ),
            quizQuestion = "Why do we preserve food?",
            options = listOf("To keep it safe and usable longer", "To make it taste bad", "To throw it away", "To attract insects"),
            correctIndex = 0
        ),
        lesson(
            id = 14,
            title = "Shelter Types",
            category = EvsCategory.SOCIETY,
            emoji = "🏠",
            stickerReward = "🏡",
            storyLines = listOf(
                "People live in different types of shelters based on climate and materials.",
                "Houses can be made of brick, wood, bamboo, mud, or concrete.",
                "Aarav sees stilt houses in Assam and flat-roofed homes in Rajasthan.",
                "A good shelter protects from rain, heat, cold, and wind.",
                "Shelter is a basic need that keeps families safe and comfortable."
            ),
            quizQuestion = "Why do people need shelter?",
            options = listOf("To stay safe from weather", "Only to store toys", "To block sunlight forever", "Shelter is not needed"),
            correctIndex = 0
        ),
        lesson(
            id = 15,
            title = "Air & Weather",
            category = EvsCategory.GEOGRAPHY,
            emoji = "🌤️",
            stickerReward = "🌬️",
            storyLines = listOf(
                "Air is all around us; we need it to breathe and plants need it too.",
                "Weather changes daily — it can be sunny, rainy, windy, or cloudy.",
                "Aarav checks the weather forecast before packing his school bag.",
                "Clean air is important; smoke and factory fumes pollute the air.",
                "Planting trees and reducing pollution help keep the air fresh."
            ),
            quizQuestion = "What do we need air for?",
            options = listOf("To breathe", "To build houses", "To cook without fire", "Nothing at all"),
            correctIndex = 0
        ),
        lesson(
            id = 16,
            title = "Soil Types",
            category = EvsCategory.NATURE,
            emoji = "🪨",
            stickerReward = "🌱",
            storyLines = listOf(
                "Soil is the top layer of Earth where plants grow their roots.",
                "Sandy soil drains water fast; clay soil holds more water.",
                "Loamy soil is best for farming because it is rich and balanced.",
                "Aarav digs in the garden and finds worms that make soil healthy.",
                "Protecting soil from erosion keeps land fertile for crops."
            ),
            quizQuestion = "Which soil is best for growing most crops?",
            options = listOf("Loamy soil", "Only sand", "Only rocks", "Plastic soil"),
            correctIndex = 0
        ),
        lesson(
            id = 17,
            title = "Community Helpers Advanced",
            category = EvsCategory.SOCIETY,
            emoji = "👨‍⚕️",
            stickerReward = "🚒",
            storyLines = listOf(
                "Community helpers include doctors, nurses, firefighters, police, and teachers.",
                "Doctors treat the sick; firefighters rescue people during fires.",
                "Police keep us safe; postal workers deliver letters and packages.",
                "Aarav thanks the sweeper who keeps his neighbourhood clean.",
                "Every helper plays a role in making our community work smoothly."
            ),
            quizQuestion = "Who treats people when they are sick?",
            options = listOf("Doctor", "Firefighter", "Carpenter", "Pilot only"),
            correctIndex = 0
        ),
        lesson(
            id = 18,
            title = "National Symbols",
            category = EvsCategory.CIVICS,
            emoji = "🦁",
            stickerReward = "🇮🇳",
            storyLines = listOf(
                "National symbols represent the pride and identity of our country.",
                "India's national animal is the tiger and the national bird is the peacock.",
                "The tricolour flag has saffron, white, and green with the Ashoka Chakra.",
                "Jana Gana Mana is our national anthem; Vande Mataram is our national song.",
                "Aarav salutes the flag and respects symbols that unite all Indians."
            ),
            quizQuestion = "What is India's national animal?",
            options = listOf("Tiger", "Lion", "Elephant", "Cow"),
            correctIndex = 0
        )
    )

    fun byId(id: Int): EvsLesson = all.first { it.id == id }

    fun byIndex(index: Int): EvsLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: EvsCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): EvsLesson = EvsLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
