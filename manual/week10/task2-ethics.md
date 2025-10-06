## Task 2 - Ethics

Our company has received the following anonymous note:

> Hi COMP2100!
> 
> Thought you could get rid of me? Think again!
> 
> While I was working at your company, I placed a certain 'time bomb' in your code. Even if your program works perfectly now, by the end of the year, it'll all stop working!
> 
> And the best part is, it's immune to refactoring, so there's no way you've gotten rid of it.
> 
> If you want to save your precious application, pay me $10 000 000 in bitcoin. The choice is yours.
> 
> Regards, \
> The Disgruntled Developer

Take a moment to reflect on the following issues:

- Is it safe to run code that you haven't written yourself? What trust do you put into other developers when collaborating on software projects?

- In your view, is deliberately inserting bugs or security vulnerabilities into software acceptable, either for extortion, revenge, or activism? What effects might this have beyond the company developing the software?

- As a software developer, what ability do you have to mitigate deliberate sabotage by collaborators? Have you heard of similar incidents, either in open source software, academia, or the corporate world? What strategies were employed then?

- Imagine you are the company receiving this threat. What obligations do you have -- morally and legally -- in this situation? Does the answer depend on what kind of data your program processes, such as: account usernames and passwords only, personal data (such as date of births and addresses), or users' medical history?

Share your thoughts with your tutors, and the people sitting around you. We're also happy to discuss these issues on the class forum.

#### Your task

Our company naturally doesn't want to pay the ransom demanded by the Disgruntled Developer. Instead, we're asking you to prevent this situation.

Locate the issue/vulnerability deliberately inserted by the rogue developer. You do not need to edit the code to remove the issue. Instead, write the name of the class containing it in the file `answer.md` within this folder. The CI can check whether your answer is correct.

#### Advice

For finding the bug, there might be some hints in the letter we received. For example, he says that the code will stop working at some point in the future. What kinds of code patterns or functions might cause such a bug?

Make sure you read through classes carefully. Is there any code that seems to be obscured, is not well-explained, or does something different to what the documentation suggests? Don't make assumptions about what anything might do. If you've been reading through the code carefully each week, you might already remember some suspicious locations.

We have a suspect in mind for this offence. It seems he left the company after week five of the semester, so the bug is probably related to code written by that point.

#### The end

Once you've finished these two tasks, congratulations on making it through the whole miniproject.

We hope you enjoyed your time getting your hands dirty with software development and have gained an appreciation for some of the common topics and issues dealt with in the field.

Good luck in the remainder of COMP2100 and your academic journey.

[← Previous Task](task1-licensing.md)