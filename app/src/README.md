<h1>Vacation Planner Mobile Application</h1>

<h2>Course</h2>
<h3>D308 – Mobile Application Development</h3>
<h4>Samantha Smith Student ID: 001474150</h4>

<hr>

<h2>Purpose of the Application</h2>

<p>
The Vacation Planner application allows users to create, view, update, and delete vacations and associated excursions.
The application uses the Room Framework to store vacation and excursion information locally on the device.
Users can create notifications for vacation and excursion dates, share vacation information through the Android sharing system,
and manage travel plans through a simple mobile interface.
</p>

<hr>

<h2>GitLab Repository</h2>

<p>
<a href="https://gitlab.com/wgu-gitlab-environment/student-repos/ssmi073/d308-mobile-application-development-android/-/tree/working-branch?ref_type=heads">
GitLab Repository Link
</a>
</p>

<hr>

<h2>Android Version Supported</h2>

<p><strong>Signed APK Deployment Version:</strong> Android 8.0 (API Level 26) and higher</p>

<p><strong>Minimum SDK:</strong> 26</p>

<p><strong>Target SDK:</strong> 36</p>

<hr>

<h2>Application Operation Instructions</h2>

<ol>
    <li>Install the signed APK on an Android device running Android 8.0 (API Level 26) or higher.</li>

</ol>

<li>Launch the Vacation Planner application.</li>

<li>Select the <strong>Enter</strong> button on the home screen to open the Vacation List screen.</li>

<li>Select the <strong>Add (+)</strong> button to create a new vacation.</li>

<li>Enter the vacation title, hotel/lodging information, start date, and end date.</li>

<li>Select <strong>Save</strong> to store the vacation.</li>

<li>Select an existing vacation from the Vacation List screen to open the Vacation Details screen.</li>

<li>From the Vacation Details screen, users can:
    <ul>
        <li>View vacation information</li>
        <li>Edit vacation information</li>
        <li>Delete a vacation</li>
        <li>Create vacation alerts</li>
        <li>Share vacation information</li>
        <li>View associated excursions</li>
    </ul>
</li>

<li>To create an excursion, open a vacation and select the <strong>Add (+)</strong> button from the Vacation Details screen.</li>

<li>Enter the excursion title and excursion date and save the excursion.</li>

<li>Select an excursion to edit, delete, or create an excursion alert.</li>

<li>The application validates:
    <ul>
        <li>Date formatting requirements</li>
        <li>Vacation end dates occurring after start dates</li>
        <li>Excursions occurring within vacation dates</li>
        <li>Deletion restrictions for vacations containing excursions</li>
    </ul>
</li>

<li>Notifications are available for:
    <ul>
        <li>Vacation start dates</li>
        <li>Vacation end dates</li>
        <li>Excursion dates</li>
    </ul>
</li>

<hr>

<h2>Application Features</h2>

<ul>
    <li>Create, view, update, and delete vacations</li>
    <li>Create, view, update, and delete excursions</li>
    <li>Associate excursions with vacations</li>
    <li>Vacation start and end alerts</li>
    <li>Excursion alerts</li>
    <li>Vacation information sharing</li>
    <li>Date validation</li>
    <li>Room database persistence</li>
</ul>
