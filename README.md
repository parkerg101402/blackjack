# Blackjack Game

A complete Java implementation of the classic Blackjack card game with interactive command-line gameplay. This project demonstrates object-oriented programming principles through card game mechanics, including deck management, card handling, and game logic.

## 📋 Overview

This Blackjack game provides a full-featured implementation of the popular casino card game. Players compete against a dealer, trying to get as close to 21 as possible without going over. The game includes proper handling of aces (which can be worth 1 or 11), face cards, and standard Blackjack rules.

## 🎯 Features

- **Complete Game Logic**: Full Blackjack gameplay with hit/stay mechanics
- **Ace Handling**: Automatic ace value switching (1 or 11) to prevent busting
- **Dealer AI**: Automated dealer that follows standard rules (hits on 16, stays on 17+)
- **Deck Management**: Full 52-card deck with shuffling
- **Face Card Support**: Proper handling of Jacks, Queens, Kings, and Aces
- **Interactive CLI**: User-friendly command-line interface
- **Game State Management**: Tracks player and dealer hands, totals, and game outcomes

## 🏗️ Project Structure

```
BlackjackGame/
├── Game.java          # Main game logic and gameplay loop
├── Card.java          # Card class with suit, value, and face card support
├── Deck.java          # Deck creation, shuffling, and card management
└── README.md          # This file
```

## 🎮 How to Play

### Compilation

```bash
javac Game.java Card.java Deck.java
```

### Execution

```bash
java Game
```

### Gameplay Flow

1. **Initial Deal**: Player receives 2 cards face up, dealer receives 2 cards (one face up, one face down)
2. **Player Turn**: 
   - View your cards and total
   - Choose to hit (take another card) or stay (end your turn)
   - Continue until you stay, get 21 (Blackjack!), or bust (over 21)
3. **Dealer Turn**: 
   - Dealer reveals face-down card
   - Dealer must hit if total is less than 17
   - Dealer stays on 17 or higher
4. **Determine Winner**: 
   - Closest to 21 without going over wins
   - Blackjack (exactly 21) beats other totals
   - Same total results in a tie

### Example Session

```
lets play Black Jack!!!
here are your first two cards
10 of hearts
5 of diamonds
your total is: 15
type 1 to take a hit, type a 2 to stay 1
your new card is a: 6 of spades
your total is: 21
Black jack!!! you win
```

## 🎴 Game Rules

- **Objective**: Get as close to 21 as possible without going over
- **Card Values**:
  - Number cards (2-10): Face value
  - Face cards (Jack, Queen, King): 10 points
  - Ace: 1 or 11 (automatically adjusted to prevent busting)
- **Blackjack**: Exactly 21 with first two cards
- **Bust**: Going over 21 (automatic loss)
- **Dealer Rules**: Must hit on 16 or less, must stay on 17 or more

## 🔍 Key Classes

### `Game.java`
- Main game loop and logic
- Handles player and dealer turns
- Manages game state and outcomes
- Interactive user input

### `Card.java`
- Represents a playing card
- Handles suit, value, and face cards
- Ace value switching functionality
- String representation

### `Deck.java`
- Creates a standard 52-card deck
- Shuffles cards using random algorithm
- Manages card distribution
- Supports configurable ace values

## 🛠️ Requirements

- Java JDK 8 or higher
- All three Java files must be in the same directory

## 📖 Educational Value

This project demonstrates:
- **Object-Oriented Programming**: Classes, objects, encapsulation
- **Game Logic**: State management and game flow
- **Data Structures**: Arrays for card storage
- **Algorithm Implementation**: Shuffling, card dealing, game rules
- **User Interaction**: Command-line input/output
- **Conditional Logic**: Complex decision-making in game mechanics

## 🎓 Course Context

This project was developed as part of a computer science course (Hopkins Project 2) focusing on:
- Object-oriented design principles
- Class relationships and interactions
- Game programming fundamentals
- Algorithm implementation

## 🐛 Known Features

- **Ace Handling**: Automatically switches ace value from 11 to 1 if player would bust
- **Dealer Intelligence**: Checks for blackjack when face-up card is a face card
- **Multiple Shuffles**: Deck is shuffled three times for better randomization
- **Input Validation**: Handles invalid user input gracefully

## 📄 License

This is an educational project. Feel free to use and modify for learning purposes.

## 👤 Author

Grant Parker

---

**Enjoy playing Blackjack!** 🎰

