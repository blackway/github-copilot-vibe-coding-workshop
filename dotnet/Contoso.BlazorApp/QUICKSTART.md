# Quick Start Guide - Contoso Blazor App

## Prerequisites

- .NET 9 SDK installed
- Backend API running on `http://localhost:8080`

## Running the Application

### 1. Navigate to the project directory
```bash
cd dotnet/Contoso.BlazorApp
```

### 2. Run the application
```bash
dotnet run --project Contoso.BlazorApp
```

The application will start and be available at:
- HTTPS: `https://localhost:5001`
- HTTP: `http://localhost:5000`

### 3. Open in browser
Navigate to one of the URLs above. You should see the Contoso Outdoor Social home page.

## First Time Setup

1. When you first open the app, you'll be prompted to enter your name
2. Enter any username to login (no password required)
3. You're now authenticated and can:
   - View posts on the home page
   - Create new posts (click the blue + button)
   - Like/unlike posts
   - Comment on posts
   - Search for users
   - View your profile

## Application Routes

- `/` - Home page (feed)
- `/post/{id}` - Post detail page
- `/search` - Search users
- `/profile` - Your profile
- `/profile/{username}` - Other user's profile

## Features

### Home Page
- View all posts from all users
- Click on a post to view details
- Like/unlike posts
- Create new posts via floating action button

### Post Detail
- View post content and author
- Edit/delete your own posts
- Like/unlike the post
- View and add comments
- Edit/delete your own comments

### Search
- Search for users by username
- View search results with post previews

### Profile
- View your own posts
- Logout button
- Create new posts

## API Configuration

The app is configured to use `http://localhost:8080` as the backend API URL.

To change this, edit `Contoso.BlazorApp.Client/Program.cs`:

```csharp
builder.Services.AddScoped(sp => new HttpClient
{
    BaseAddress = new Uri("http://localhost:8080") // Change this URL
});
```

## Development Mode

For development with hot reload:

```bash
dotnet watch --project Contoso.BlazorApp
```

This will automatically rebuild and refresh the browser when you make changes.

## Building for Production

### Debug Build
```bash
dotnet build
```

### Release Build
```bash
dotnet build -c Release
```

### Publish
```bash
dotnet publish -c Release -o ./publish
```

The published output will be in the `./publish` directory.

## Troubleshooting

### Application doesn't start
- Ensure .NET 9 SDK is installed: `dotnet --version`
- Check that ports 5000/5001 are not already in use

### Cannot connect to API
- Verify backend API is running on `http://localhost:8080`
- Check browser console for CORS errors
- Verify API endpoints match the expected format

### LocalStorage issues
- Clear browser local storage
- Check browser console for any storage quota errors

### Build errors
- Clean the solution: `dotnet clean`
- Restore packages: `dotnet restore`
- Rebuild: `dotnet build`

## Project Structure

```
Contoso.BlazorApp/
├── Contoso.BlazorApp/              # Server project (host)
│   ├── Components/
│   ├── Properties/
│   ├── wwwroot/
│   └── Program.cs
├── Contoso.BlazorApp.Client/       # Client project (WebAssembly)
│   ├── Components/                  # Reusable components
│   │   ├── Comment/
│   │   ├── Common/
│   │   ├── Modal/
│   │   └── Post/
│   ├── Models/                      # Data models
│   ├── Pages/                       # Route pages
│   ├── Services/                    # Business logic
│   └── Program.cs
├── README.md
├── MIGRATION.md
└── QUICKSTART.md (this file)
```

## Next Steps

1. Explore the codebase
2. Make your first post
3. Try searching for users
4. Check out your profile
5. Review the code to understand Blazor patterns

## Additional Resources

- [Blazor Documentation](https://docs.microsoft.com/aspnet/core/blazor)
- [Blazored.LocalStorage](https://github.com/Blazored/LocalStorage)
- [Tailwind CSS](https://tailwindcss.com)

## Support

For issues or questions, refer to:
- `README.md` - Detailed project documentation
- `MIGRATION.md` - Migration details from React
- Source code comments
