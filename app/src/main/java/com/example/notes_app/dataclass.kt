package com.example.notes_app

data class note(

    val title: String,
    val content: String
)



val notelist = listOf(
    note(title = "Exam", content = "My exams are from 10 November"),
    note(title = "Morning", content = "I have to wake up at 5 am"),
    note(title = "Dinner", content = "I will do dinner at 10 pm"),
    note(title = "Workout", content = "Go to gym in the evening"),
    note(title = "Study", content = "Revise Jetpack Compose"),
    note(title = "Meeting", content = "Team meeting at 3 pm"),
    note(title = "Shopping", content = "Buy groceries today"),
    note(title = "Travel", content = "Plan weekend trip"),
    note(title = "Reminder", content = "Pay electricity bill"),
    note(title = "Project", content = "Finish UI for notes app"),
    note(title = "Call", content = "Call parents at night"),
    note(title = "Food", content = "Eat healthy meals"),
    note(title = "Reading", content = "Read 10 pages today"),
    note(title = "Practice", content = "Practice Compose layouts"),
    note(title = "Bug", content = "Fix crash issue"),
    note(title = "Ideas", content = "Think about new app ideas"),
    note(title = "Sleep", content = "Sleep before 11 pm"),
    note(title = "Water", content = "Drink enough water"),
    note(title = "Focus", content = "Avoid distractions"),
    note(title = "Goal", content = "Become good Android developer")
)
