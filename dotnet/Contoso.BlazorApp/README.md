# Contoso Outdoor Social - Blazor Web App

This is a Blazor Web App migration of the React-based social media application.

## Project Structure

### Client Project (`Contoso.BlazorApp.Client`)
- **Models/**: Data models (User, Post, Comment)
- **Services/**: API and Authentication services
  - `AuthService.cs`: User authentication with LocalStorage
  - `ApiService.cs`: HTTP client for backend API
- **Components/**: Reusable Blazor components
  - **Common/**: Layout, NavBar, NavItem, FloatingActionButton
  - **Post/**: PostCard
  - **Comment/**: CommentInput, CommentItem
  - **Modal/**: Modal, PostingModal, NameInputModal
- **Pages/**: Main application pages
  - `Home.razor`: Home feed with posts
  - `PostDetail.razor`: Individual post view with comments
  - `Search.razor`: User search functionality
  - `Profile.razor`: User profile page

### Server Project (`Contoso.BlazorApp`)
- Hosts the Blazor WebAssembly client
- Serves static assets and provides routing

## Migration Details

### React to Blazor Component Mapping

| React Component | Blazor Component | Notes |
|----------------|------------------|-------|
| `App.jsx` | `Program.cs` + `Routes.razor` | Routing configured in Routes.razor |
| `AuthContext.jsx` | `AuthService.cs` | Converted to injectable service |
| `apiClient.js` | `ApiService.cs` | HTTP client with header management |
| `Layout.jsx` | `Layout.razor` | Reusable layout component |
| `NavBar.jsx` | `NavBar.razor` + `NavItem.razor` | Split into two components |
| `PostCard.jsx` | `PostCard.razor` | Direct migration |
| `CommentInput.jsx` | `CommentInput.razor` | Direct migration |
| `CommentItem.jsx` | `CommentItem.razor` | Direct migration |
| `Modal.jsx` | `Modal.razor` | Using JSInterop for body overflow |
| `PostingModal.jsx` | `PostingModal.razor` | Direct migration |
| `NameInputModal.jsx` | `NameInputModal.razor` | Direct migration |
| `FloatingActionButton.jsx` | `FloatingActionButton.razor` | Direct migration |
| `HomePage.jsx` | `Home.razor` | Direct migration |
| `PostDetailPage.jsx` | `PostDetail.razor` | Direct migration |
| `SearchPage.jsx` | `Search.razor` | Direct migration |
| `ProfilePage.jsx` | `Profile.razor` | Direct migration |

### Key Technologies

- **.NET 9**: Latest .NET framework
- **Blazor WebAssembly**: Client-side Blazor for interactive UI
- **Blazored.LocalStorage**: NuGet package for browser LocalStorage access
- **Tailwind CSS**: Using CDN for styling (same as React app)
- **System.Net.Http.Json**: Built-in JSON serialization

### Configuration

The app is configured to connect to the backend API at `http://localhost:8080`.
This can be changed in `Contoso.BlazorApp.Client/Program.cs`:

```csharp
builder.Services.AddScoped(sp => new HttpClient
{
    BaseAddress = new Uri("http://localhost:8080")
});
```

### Authentication

- Uses `Blazored.LocalStorage` to persist user information
- Mimics React's `useAuth` hook pattern with `AuthService`
- Authentication state changes trigger UI updates via events

### Styling

- Tailwind CSS loaded via CDN in `Components/App.razor`
- All CSS classes match the React application exactly
- Dark mode support maintained

## Running the Application

### Prerequisites

- .NET 9 SDK installed
- Backend API running on `http://localhost:8080`

### Development

```bash
cd Contoso.BlazorApp
dotnet run
```

The application will be available at `https://localhost:5001` or `http://localhost:5000`.

### Build

```bash
dotnet build
```

### Publish

```bash
dotnet publish -c Release
```

## Differences from React Version

1. **Type Safety**: Full C# type safety throughout the application
2. **Dependency Injection**: Services are registered and injected via DI container
3. **JSInterop**: Used sparingly for browser APIs (confirm dialogs, body overflow)
4. **Event Handling**: Uses Blazor's EventCallback pattern instead of JavaScript callbacks
5. **State Management**: Component-level state with no need for Context providers (uses services)

## Features

- ✅ User authentication with username
- ✅ Create, edit, delete posts
- ✅ Like/unlike posts
- ✅ Comment on posts
- ✅ Edit/delete own comments
- ✅ Search users by username
- ✅ User profile pages
- ✅ Responsive design with Tailwind CSS
- ✅ Dark mode support

## Future Enhancements

- Replace Tailwind CDN with compiled CSS for production
- Add real-time updates with SignalR
- Implement proper authentication with JWT tokens
- Add image upload functionality
- Implement pagination for posts and comments
