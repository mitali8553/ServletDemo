<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
</head>

<body>

<div class="container">
    <h2>Add Student</h2>

    <form action="add-student" method="post">
        <div class="input-box">
            <input type="text" name="fname" placeholder="Enter Name" required />
        </div>

        <div class="input-box">
            <input type="text" name="city" placeholder="Enter City" required />
        </div>

        <button type="submit" class="btn">Save</button>
    </form>

    <a href="list" class="link">Show Students</a>
</div>

</body>
</html>
